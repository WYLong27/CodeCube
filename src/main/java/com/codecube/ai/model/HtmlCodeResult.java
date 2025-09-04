package com.codecube.ai.model;

import dev.langchain4j.model.output.structured.Description;
import lombok.Data;

@Description("生成 HTML 代码文件的结果")
@Data
public class HtmlCodeResult {

    /**
     * HTML 代码
     */
    @Description("HTML代码文件")
    private String htmlCode;

    /**
     * 描述信息
     */
    @Description("描述信息")
    private String description;
}
