package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;

/* compiled from: EditorLinearListView.java */
/* loaded from: classes8.dex */
public final class zk6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13032a;
    public final /* synthetic */ EditorLinearListView b;

    public zk6(int i, EditorLinearListView editorLinearListView) {
        this.b = editorLinearListView;
        this.f13032a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.f(this.f13032a, false);
    }
}
