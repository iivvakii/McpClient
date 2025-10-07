package org.example.mcpclient;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;

@RestController
public class ToolsController {

    private final ToolCallbackProvider toolCallbackProvider;

    public ToolsController(ToolCallbackProvider toolCallbackProvider) {
        this.toolCallbackProvider = toolCallbackProvider;
    }

    @GetMapping("/tools")
    public Object listTools() {
        return Arrays.stream(toolCallbackProvider.getToolCallbacks()).toList();
    }
}
