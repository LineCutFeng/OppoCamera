package com.oplus.ocs.base.common.api;

import android.os.Looper;
import android.os.Message;
import com.oplus.aiunit.vision.ldo;
import com.oplus.aiunit.vision.otl;

/* loaded from: classes11.dex */
public final class f<T> {

    /* renamed from: a  reason: collision with root package name */
    public int f15977a;
    public final f<T>.c b;

    /* loaded from: classes11.dex */
    public interface a<T> {
    }

    /* loaded from: classes11.dex */
    public interface b<T> {
    }

    /* loaded from: classes11.dex */
    public class c extends ldo {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            boolean z = true;
            if (message.what != 1) {
                z = false;
            }
            if (z) {
                int i = message.arg1;
                f fVar = f.this;
                if (i == 0) {
                    fVar.getClass();
                } else {
                    fVar.getClass();
                }
            } else {
                throw new IllegalArgumentException();
            }
        }
    }

    public f(Looper looper, otl otl) {
        this.b = new c(looper);
    }
}
