Best Practices Recommendations

- Scenario	Recommended Settings
- Factual Q&A / Knowledge tasks	    topP=0.3-0.5, topK=10-20, presencePenalty=0
- Code generation / math problems	topP=0.5-0.7, topK=20-30, presencePenalty=0
- Creative writing / brainstorming	topP=0.9-1.0, topK=40-50, presencePenalty=0.5-0.7
- Chatbots / conversational AI	    topP=0.8-0.95, topK=30-40, presencePenalty=0.25-0.5
- Deterministic / production APIs	topK=1 (or topP=0), presencePenalty=0





Common Misconceptions
❌ Incorrect	✅ Correct  
Higher topP = better quality	Higher topP = more diversity, not better quality  
topK=1 is best for accuracy	topK=1 gives deterministic but not necessarily correct answers  
Presence penalty increases quality	Presence penalty reduces repetition, which doesn't always improve quality  
Set both topP and topK for best control	Setting both can cause contradictions; topK overrides topP when both set

Roles:  
User : What the user say or ask. Example "Todays weather of Bhilai"
System: Instruction for how the LLM should behave. Example: "As System Adminstrator "
Assistant: The LLM's response.
Function: Special instruction to run a function or fetch data.