package com.oplus.aiunit.vision;

import android.view.DragEvent;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: DragEventProxy.java */
/* loaded from: classes8.dex */
public final class wu5 implements View.OnDragListener {

    /* renamed from: a  reason: collision with root package name */
    public MotionEvent f11860a;
    public final v9e b;

    public wu5(v9e v9e, MotionEvent motionEvent) {
        this.f11860a = motionEvent;
        this.b = v9e;
    }

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        int action = dragEvent.getAction();
        v9e v9e = this.b;
        if (action != 1) {
            if (action != 2) {
                if (action == 3) {
                    this.f11860a = null;
                    if (v9e != null) {
                        v9e.S0(dragEvent.getX(), dragEvent.getY());
                    }
                } else if (action != 4) {
                    if (action == 6 && v9e != null) {
                        v9e.x1();
                    }
                } else if (v9e != null) {
                    boolean result = dragEvent.getResult();
                    dragEvent.getX();
                    dragEvent.getY();
                    v9e.C0(result);
                }
            } else if (v9e != null) {
                v9e.a0(dragEvent.getX(), dragEvent.getY());
            }
            return false;
        } else if (v9e == null) {
            return true;
        } else {
            if (this.f11860a != null) {
                kg8.b("DragEventProxy", 3, "downEvent is " + this.f11860a);
                v9e.g1(this.f11860a.getRawX(), this.f11860a.getRawY());
                return true;
            }
            kg8.b("DragEventProxy", 3, "downEvent is null, use dragEvent");
            v9e.g1(dragEvent.getX(), dragEvent.getY());
            return true;
        }
    }
}
