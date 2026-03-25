package com.flower.inventory.label.application.service;

import com.flower.inventory.label.application.port.in.RecordLabelPrintCommand;
import com.flower.inventory.label.application.port.in.RecordLabelPrintUseCase;
import com.flower.inventory.label.application.port.out.SaveLabelPrintHistoryPort;
import com.flower.inventory.label.domain.LabelPrintHistory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RecordLabelPrintService implements RecordLabelPrintUseCase {

    private final SaveLabelPrintHistoryPort saveLabelPrintHistoryPort;

    public RecordLabelPrintService(SaveLabelPrintHistoryPort saveLabelPrintHistoryPort) {
        this.saveLabelPrintHistoryPort = saveLabelPrintHistoryPort;
    }

    @Override
    public void record(RecordLabelPrintCommand command) {
        saveLabelPrintHistoryPort.save(LabelPrintHistory.create(
                command.productId(), command.labelType(), command.printedCount(), command.printedBy()
        ));
    }
}
