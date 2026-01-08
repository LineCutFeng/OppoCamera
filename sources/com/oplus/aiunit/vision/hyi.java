package com.oplus.aiunit.vision;

import android.graphics.Typeface;
import androidx.core.content.res.ResourcesCompat;
import com.oplus.tbl.exoplayer2.audio.AudioRendererEventListener;
import com.oplus.tbl.exoplayer2.effect.MultipleInputVideoGraph;
import java.security.KeyStoreException;
import java.util.HashSet;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class hyi implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5278a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hyi(int i, Object obj, Object obj2) {
        this.f5278a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f5278a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ((ResourcesCompat.FontCallback) obj2).lambda$callbackSuccessAsync$0((Typeface) obj);
                return;
            case 1:
                a05 a05 = (a05) obj2;
                String str = (String) obj;
                a05.getClass();
                try {
                    HashSet hashSet = new HashSet();
                    hashSet.add(str);
                    o9n.j(a05.c, hashSet, a05.j, -1);
                    return;
                } catch (KeyStoreException e) {
                    a0c.d("CryptoCore", "checkBizCert failed to store the downloaded " + str + " certificate record locally. " + e);
                    return;
                }
            case 2:
                AudioRendererEventListener.EventDispatcher.d((AudioRendererEventListener.EventDispatcher) obj2, (Exception) obj);
                return;
            default:
                MultipleInputVideoGraph.c((MultipleInputVideoGraph) obj2, (InterruptedException) obj);
                return;
        }
    }
}
