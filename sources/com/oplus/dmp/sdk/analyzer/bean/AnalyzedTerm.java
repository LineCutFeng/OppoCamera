package com.oplus.dmp.sdk.analyzer.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

@Keep
/* loaded from: classes5.dex */
public class AnalyzedTerm {
    @SerializedName("characterPos")
    private int characterPos;
    @SerializedName("isStopword")
    private boolean isStopword;
    @SerializedName("synTerms")
    private final List<SynTerm> synTerms;
    @SerializedName(GalleryOpenProvider.COLUMN_TAGS)
    private HashSet<String> tags;
    @SerializedName("termPos")
    private int termPos;
    @SerializedName("weight")
    private double weight;
    @SerializedName("word")
    private String word;
    @SerializedName("wordClass")
    private String wordClass;

    /* loaded from: classes5.dex */
    public static class SynTerm {
        @SerializedName("similarity")
        private final double similarity;
        @SerializedName("synWord")
        private final String synWord;

        public SynTerm(String str, double d) {
            this.synWord = str;
            this.similarity = d;
        }

        public double getSimilarity() {
            return this.similarity;
        }

        public String getSynWord() {
            return this.synWord;
        }
    }

    public AnalyzedTerm(String str) {
        this.synTerms = new ArrayList();
        this.tags = new HashSet<>();
        this.termPos = 0;
        this.characterPos = 0;
        this.word = str;
    }

    public static AnalyzedTerm buildDefaultInstance(String str, int i) {
        return new AnalyzedTerm(str, 1.0d, 1, i, false);
    }

    public void addSynTerm(SynTerm synTerm) {
        this.synTerms.add(synTerm);
    }

    public void addTag(String str) {
        this.tags.add(str);
    }

    public void addTags(List<String> list) {
        this.tags.addAll(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.word, ((AnalyzedTerm) obj).word);
    }

    public int getCharacterPos() {
        return this.characterPos;
    }

    public List<SynTerm> getSynTerms() {
        return this.synTerms;
    }

    public HashSet<String> getTags() {
        return this.tags;
    }

    public int getTermPos() {
        return this.termPos;
    }

    public double getWeight() {
        return this.weight;
    }

    public String getWord() {
        return this.word;
    }

    public String getWordClass() {
        return this.wordClass;
    }

    public int hashCode() {
        return Objects.hash(this.word);
    }

    public boolean isStopword() {
        return this.isStopword;
    }

    public void setCharacterPos(int i) {
        this.characterPos = i;
    }

    public void setStopword(boolean z) {
        this.isStopword = z;
    }

    public void setTermPos(int i) {
        this.termPos = i;
    }

    public void setWeight(double d) {
        this.weight = d;
    }

    public void setWord(String str) {
        this.word = str;
    }

    public void setWordClass(String str) {
        this.wordClass = str;
    }

    public void addSynTerm(String str, double d) {
        this.synTerms.add(new SynTerm(str, d));
    }

    public AnalyzedTerm() {
        this.synTerms = new ArrayList();
        this.tags = new HashSet<>();
        this.termPos = 0;
        this.characterPos = 0;
    }

    public AnalyzedTerm(String str, double d, int i, int i2, boolean z) {
        this.synTerms = new ArrayList();
        this.tags = new HashSet<>();
        this.word = str;
        this.weight = d;
        this.isStopword = z;
        this.termPos = i;
        this.characterPos = i2;
    }
}
