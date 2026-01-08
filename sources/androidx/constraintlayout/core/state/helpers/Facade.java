package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.widgets.ConstraintWidget;

/* loaded from: classes.dex */
public interface Facade {
    @Override // androidx.constraintlayout.core.state.Reference
    void apply();

    @Override // androidx.constraintlayout.core.state.Reference
    ConstraintWidget getConstraintWidget();
}
