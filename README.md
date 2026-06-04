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
- Ollama https://docs.ollama.com/windows : Installed ollama in my local system and pointing to model llama3. TInstalled Ollama on my local system and configured it to use the Llama 3 model. This model runs locally with limited resources, requiring system memory greater than 4.6 GiB. Api response take some amount of time.  
Start Command : **ollama run <model>**  
#*ollama run llama3*  
Check ollama status: http://localhost:11434/  
Response **Ollama is running**

Note: Ensure your system has sufficient memory; otherwise, Ollama will throw an error when starting.



Note: Please do not put api_key in the property file, pass as environment variables. 
STS: Project -->Run as -->Run COnfiguration --> Environment Tab Add API key

**Branches:**
- init-setup: Initial set of project using Spring Initializr https://start.spring.io/
- feature_openAIchat: Add basic feature of get response from openAI model using ChatModel and ChatClient
- feature_multi_model: Using GoogeGenAI, DeepSeek, OpenAI model in the project 
- feature_ollama_local:Using the **ollama llama3 model** installed locally

