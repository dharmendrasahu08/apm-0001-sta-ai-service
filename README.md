# apm-0001-sta-ai-service

## Project setup
This is a Spring AI-based project exploring the AI capabilities of Spring AI. The application requires API keys from various GenAI model providers, including Google GenAI, DeepSeek, and OpenAI.

Technology Stack
- Java Version: 25
- Spring Boot: 4
- IDE: STS

Find the list of model below.

- GoogeGenAI https://aistudio.google.com/
- DeepSeek   http://platform.deepseek.com/
- OpenAI https://platform.openai.com/


Note: Please do not put api_key in the property file, pass as environment variables. 
STS: Project -->Run as -->Run COnfiguration --> Environment Tab Add API key

Branches:
- init-setup: Initial set of project using Spring Initializr https://start.spring.io/
- feature_openAIchat: Add basic feature of get response from openAI model using ChatModel and ChatClient
- feature_multi_model: Using GoogeGenAI, DeepSeek, OpenAI model in the project 

