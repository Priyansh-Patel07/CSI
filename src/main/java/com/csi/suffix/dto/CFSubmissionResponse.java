package com.csi.suffix.dto;

import lombok.Data;
import java.util.List;

@Data
public class CFSubmissionResponse {
    private String status;
    private List<Result> result;

    @Data
    public static class Result {
        private String verdict;
        private String source;   // Code
    }
}