package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import android.view.View;
import com.coui.appcompat.springchain.COUIChainDecorator;
import com.oplus.gallery.photoeditor.widget.EditorBottomActionBar;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class tj2 implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10367a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tj2(Object obj, int i) {
        this.f10367a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i = this.f10367a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return COUIChainDecorator.a((COUIChainDecorator) obj, view, motionEvent);
            default:
                EditorBottomActionBar editorBottomActionBar = (EditorBottomActionBar) obj;
                if (editorBottomActionBar.q == null || motionEvent.getAction() != 0) {
                    return false;
                }
                ((hs6) editorBottomActionBar.q).i();
                return false;
        }
    }
}
