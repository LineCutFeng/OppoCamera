package com.oplus.dmp.sdk.aiask.data;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AbsHighlight.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016J\u001e\u0010\u000b\u001a\u00020\f2\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/data/AbsHighlight;", "", "()V", "highlightWords", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getHighlightWords", "getHighlights", "", "Lcom/oplus/dmp/sdk/aiask/data/StringHighlight;", "setHighlightWords", "", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAbsHighlight.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsHighlight.kt\ncom/oplus/dmp/sdk/aiask/data/AbsHighlight\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,43:1\n1855#2,2:44\n*S KotlinDebug\n*F\n+ 1 AbsHighlight.kt\ncom/oplus/dmp/sdk/aiask/data/AbsHighlight\n*L\n38#1:44,2\n*E\n"})
/* loaded from: classes5.dex */
public abstract class AbsHighlight {
    private ArrayList<String> highlightWords = new ArrayList<>();

    public final ArrayList<String> getHighlightWords() {
        for (StringHighlight stringHighlight : getHighlights()) {
            this.highlightWords.addAll(stringHighlight.getHighlightWord());
        }
        return this.highlightWords;
    }

    public List<StringHighlight> getHighlights() {
        return CollectionsKt.emptyList();
    }

    public final void setHighlightWords(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "highlightWords");
        this.highlightWords = arrayList;
    }
}
