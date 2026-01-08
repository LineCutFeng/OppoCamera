package com.oplus.aiunit.ocr.result;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: CharWord.kt */
/* loaded from: classes7.dex */
public final class CharWord {
    private final String character;
    private final Float confidence;

    public CharWord(String str, Float f) {
        this.character = str;
        this.confidence = f;
    }

    public static /* synthetic */ CharWord copy$default(CharWord charWord, String str, Float f, int i, Object obj) {
        if ((i & 1) != 0) {
            str = charWord.character;
        }
        if ((i & 2) != 0) {
            f = charWord.confidence;
        }
        return charWord.copy(str, f);
    }

    public final String component1() {
        return this.character;
    }

    public final Float component2() {
        return this.confidence;
    }

    public final CharWord copy(String str, Float f) {
        return new CharWord(str, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CharWord)) {
            return false;
        }
        CharWord charWord = (CharWord) obj;
        if (Intrinsics.areEqual(this.character, charWord.character) && Intrinsics.areEqual((Object) this.confidence, (Object) charWord.confidence)) {
            return true;
        }
        return false;
    }

    public final String getCharacter() {
        return this.character;
    }

    public final Float getConfidence() {
        return this.confidence;
    }

    public int hashCode() {
        int i;
        String str = this.character;
        int i2 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = i * 31;
        Float f = this.confidence;
        if (f != null) {
            i2 = f.hashCode();
        }
        return i3 + i2;
    }

    public String toString() {
        String str = this.character;
        Float f = this.confidence;
        return "CharWord(character=" + str + ", confidence=" + f + ")";
    }
}
