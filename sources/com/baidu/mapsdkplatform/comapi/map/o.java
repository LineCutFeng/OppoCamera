package com.baidu.mapsdkplatform.comapi.map;

import android.os.Message;

/* compiled from: LocalMapNotifier.java */
/* access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    private n f927a;

    public void a(n nVar) {
        this.f927a = nVar;
    }

    public void b(n nVar) {
        this.f927a = null;
    }

    public void a(Message message) {
        if (message.what == 65289) {
            int i = message.arg1;
            if (!(i == 12 || i == 101 || i == 102)) {
                switch (i) {
                    case -1:
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        break;
                    default:
                        return;
                }
            }
            n nVar = this.f927a;
            if (nVar != null) {
                nVar.a(i, message.arg2);
            }
        }
    }
}
