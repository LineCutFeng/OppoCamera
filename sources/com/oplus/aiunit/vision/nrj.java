package com.oplus.aiunit.vision;

import android.os.Bundle;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: Selection.kt */
/* loaded from: classes8.dex */
public interface nrj {

    /* compiled from: Selection.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    int enterSelectionMode();

    void exitSelectionMode();

    int getSelectedItemCount();

    void getSelectedItemImageAndVideoCount(Function1<? super Bundle, Unit> function1);

    void getSelectedItemSpecifiedInfo(List<String> list, Function1<? super Bundle, Unit> function1);

    Set<fue> getSelectedItems();

    boolean isItemSelected(int i);

    boolean selectItem(int i, boolean z);

    boolean selectItems(Set<Integer> set, boolean z);

    void submitSelection(Function1<? super Set<fue>, Unit> function1);

    boolean toggleItemSelection(int i);

    boolean unselectItem(int i, boolean z);

    boolean unselectItems(Set<Integer> set, boolean z);
}
