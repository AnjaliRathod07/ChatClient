# ShopSphere-AI

An agentic e-commerce customer support assistant built with **Java 21**, **Spring Boot 4.1.2**, **Spring AI 2.0.1**, **Google Gemini**, and **MySQL 8**. ShopSphere-AI combines Retrieval-Augmented Generation (RAG) over store policy documents with transactional database `@Tool` execution and JDBC-backed persistent conversation memory.

---

## Key Capabilities

* **Transactional Agentic Tool Calling (`@Tool`):** Executes live read and write operations against MySQL—browsing product inventory, tracking order statuses, placing new orders with automatic stock deduction, and cancelling eligible orders.
* **Hybrid RAG + Tool Routing:** Uses Spring AI's `RetrievalAugmentationAdvisor` with a custom `ContextualQueryAugmenter` prompt template so the model grounds return, refund, and shipping answers in `store-policies.txt` without blocking live database tool calls.
* **Zero-Native-Dependency Retriever:** Implements a lightweight, pure-Java `DocumentRetriever` over `store-policies.txt`, eliminating external vector database or native ONNX runtime dependencies.
* **Cross-Restart Chat Memory:** Persists multi-turn conversations per `conversationId` in MySQL (`SPRING_AI_CHAT_MEMORY`) using `MessageChatMemoryAdvisor` and a 20-message sliding window (`MessageWindowChatMemory`).
* **Java 21 Virtual Threads:** Configured with `spring.threads.virtual.enabled=true` to handle blocking LLM API and JDBC I/O efficiently.
* **Centralized Exception Handling:** Uses `@RestControllerAdvice` (`GlobalExceptionHandler`) to catch runtime and validation errors and return structured JSON error responses.

---

## Architecture Overview

```text
+-----------------------+
|   Browser Chat UI     |  (static/index.html - Session ID + Quick Actions)
+-----------+-----------+
            |  GET /api/chat?conversationId={id}&message={text}
            v
+-----------------------+
|    ChatController     |  (Spring MVC + Java 21 Virtual Threads)
+-----------+-----------+
            |
            v
+-------------------------------------------------------------------+
|                   Spring AI ChatClient Pipeline                   |
|                                                                   |
|  1. MessageChatMemoryAdvisor  ---> MySQL (SPRING_AI_CHAT_MEMORY)  |
|  2. RetrievalAugmentationAdvisor -> DocumentRetriever             |
|                                     (classpath:store-policies.txt)|
|  3. ToolCallingAdvisor ----------> OrderTools (@Tool Beans)       |
|                                     |-- View Catalog & Stock      |
|                                     |-- Track Order Status        |
|                                     |-- Place Order (TX)          |
|                                     +-- Cancel Order (TX)         |
+-----------+-----------------------------------+-------------------+
            |                                   |
            v                                   v
+-----------------------+           +-----------------------+
|  Google Gemini API    |           |       MySQL 8         |
| (gemini-3.5-flash-lite|           |  - product            |
+-----------------------+           |  - orders             |
                                    |  - SPRING_AI_CHAT_    |
                                    |    MEMORY             |
                                    +-----------------------+
## Project Structure

shopsphere-ai/
├── pom.xml
└── src/main/
    ├── java/com/chatClient/
    │   ├── ChatClientApplication.java          # Application entry point & sample data loader
    │   ├── Controller/
    │   │   ├── ChatController.java             # REST endpoint & ChatClient advisor wiring
    │   │   └── GlobalExceptionHandler.java     # @RestControllerAdvice JSON error responses
    │   ├── config/
    │   │   └── RagConfig.java                  # DocumentRetriever bean for store-policies.txt
    │   ├── entity/                             # Product & Order JPA entities
    │   ├── repository/                         # Spring Data JPA repositories
    │   └── tool/
    │       └── OrderTools.java                 # @Tool methods for catalog & order lifecycle
    └── resources/
        ├── application.properties              # Gemini, MySQL, JPA & Virtual Thread config
        ├── store-policies.txt                  # RAG knowledge base (Returns, Cancellations, Shipping)
        └── static/
            └── index.html                      # Interactive browser chat UI
