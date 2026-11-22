// SPDX-License-Identifier: GPL-3.0-only
package helium314.keyboard.latin.tableime;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import helium314.keyboard.latin.InputStyle;
import helium314.keyboard.latin.suggestions.SuggestedWordInfo;
import helium314.keyboard.latin.suggestions.SuggestedWords;

import java.util.ArrayList;

public class TableImeSuggestedWords extends SuggestedWords {

    public TableImeSuggestedWords(
            @NonNull final ArrayList<SuggestedWordInfo> candidates,
            final int sequenceNumber
    ) {
        this(candidates, sequenceNumber, false);
    }

    public TableImeSuggestedWords(
            @NonNull final ArrayList<SuggestedWordInfo> candidates,
            final int sequenceNumber,
            final boolean isPrediction
    ) {
        super(
                candidates,
                null /* rawSuggestions */,
                candidates.isEmpty() ? null : candidates.get(0) /* typedWordInfo */,
                !candidates.isEmpty() /* typedWordValid */,
                false /* willAutoCorrect: disable auto-correction underline (blue highlight) */,
                false /* isObsoleteSuggestions */,
                isPrediction ? InputStyle.PREDICTION : InputStyle.NONE,
                sequenceNumber
        );
    }

    public static TableImeSuggestedWords empty(final int sequenceNumber) {
        return new TableImeSuggestedWords(new ArrayList<>(0), sequenceNumber, false);
    }

    @Override
    public boolean isTableIme() {
        return true;
    }

    @Override
    public int getWordCountToShow() {
        return size();
    }

    @Nullable
    @Override
    public SuggestedWordInfo getAutoCorrectionWordInfo() {
        if (isPrediction()) return null;
        return getSuggestedWordInfoList().isEmpty() ? null : getSuggestedWordInfoList().get(0);
    }

    @Nullable
    @Override
    public String getAutoCorrectionWord() {
        if (isPrediction()) return null;
        return getSuggestedWordInfoList().isEmpty() ? null : getSuggestedWordInfoList().get(0).getWord();
    }

    @Nullable
    @Override
    public SuggestedWordInfo getAutoCommitCandidate() {
        if (isPrediction()) return null;
        return getSuggestedWordInfoList().isEmpty() ? null : getSuggestedWordInfoList().get(0);
    }
}
