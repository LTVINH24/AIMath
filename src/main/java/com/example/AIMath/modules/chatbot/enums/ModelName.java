package com.example.AIMath.modules.chatbot.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ModelName {
    GEMINI_2_0_FLASH("gemini-2.0-flash"),
    GEMINI_2_5_FLASH("gemini-2.5-flash"),
    GEMINI_2_5_FLASH_LITE("gemini-2.5-flash-lite"),
    GEMINI_2_5_PRO("gemini-2.5-pro"),
    GEMINI_3_FLASH("gemini-3-flash"),
    LLAMA_4_SCOUT("llama-4-scout");
    private final String apiName;
}
