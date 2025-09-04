package com.codecube.ai.model;

import dev.langchain4j.model.output.structured.Description;
import lombok.Data;

@Description("生成多个代码文件的结果")
@Data
public class MultiFileCodeResult {

    /**
     * HTML 代码
     */
    @Description("HTML代码文件")
    private String htmlCode;

    /**
     * CSS 代码
     */
    @Description("css代码")
    private String cssCode;

    /**
     * JavaScript 代码
     */
    @Description("JavaScript代码")
    private String jsCode;

    /**
     * 描述信息
     */
    @Description("描述信息")
    private String description;
}
