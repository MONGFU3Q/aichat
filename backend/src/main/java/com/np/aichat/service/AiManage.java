package com.np.aichat.service;

import com.volcengine.ark.runtime.model.bot.completion.chat.BotChatCompletionRequest;
import com.volcengine.ark.runtime.model.bot.completion.chat.BotChatCompletionResult;
import com.volcengine.ark.runtime.model.completion.chat.ChatMessage;
import com.volcengine.ark.runtime.model.completion.chat.ChatMessageRole;
import com.volcengine.ark.runtime.service.ArkService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
@Service
public class AiManage {

    @Resource
    private ArkService arkService;
    public String doChat(String userPrompt, String systemPrompt){
        final List<ChatMessage> messages = new ArrayList<>();
        final ChatMessage systemMessage = ChatMessage.builder().role(ChatMessageRole.SYSTEM).content(systemPrompt).build();
        final ChatMessage userMessage = ChatMessage.builder().role(ChatMessageRole.USER).content(userPrompt).build();
        messages.add(systemMessage);
        messages.add(userMessage);
        return doChat(messages);

    }

    //允许用户传入任意条消息;
    public String doChat(List<ChatMessage> messages) {

        if (messages == null || messages.isEmpty()) {
            return "消息列表为空，无法生成回复";
        }

        BotChatCompletionRequest chatCompletionRequest = BotChatCompletionRequest.builder()
                .botId("bot-20251204175908-dpbkr")
                .messages(messages)
                .build();

        BotChatCompletionResult chatCompletionResult =  arkService.createBotChatCompletion(chatCompletionRequest);
        if(chatCompletionResult.getChoices() == null || chatCompletionResult.getChoices().isEmpty()) {
            //return "没有返回结果";
            throw new RuntimeException("AI没有返回结果");
        }
        return (String)chatCompletionResult.getChoices().get(0).getMessage().getContent();
    }
}
