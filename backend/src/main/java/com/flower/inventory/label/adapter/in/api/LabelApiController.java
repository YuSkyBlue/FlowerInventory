package com.flower.inventory.label.adapter.in.api;

import com.flower.inventory.label.application.port.in.GenerateLabelUseCase;
import com.flower.inventory.label.application.port.in.RecordLabelPrintUseCase;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/labels")
public class LabelApiController {

    private final GenerateLabelUseCase generateLabelUseCase;
    private final RecordLabelPrintUseCase recordLabelPrintUseCase;

    public LabelApiController(GenerateLabelUseCase generateLabelUseCase,
                              RecordLabelPrintUseCase recordLabelPrintUseCase) {
        this.generateLabelUseCase = generateLabelUseCase;
        this.recordLabelPrintUseCase = recordLabelPrintUseCase;
    }

    @GetMapping("/{productId}")
    public LabelDataResponse getLabel(@PathVariable Long productId,
                                      @RequestParam(required = false) Integer printCount) {
        return LabelDataResponse.from(generateLabelUseCase.generate(productId, printCount));
    }

    @PostMapping("/print-history")
    public void recordPrintHistory(@RequestBody @Valid RecordLabelPrintRequest request) {
        recordLabelPrintUseCase.record(request.toCommand());
    }
}
