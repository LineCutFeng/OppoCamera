package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ljk;
import com.oplus.gallery.foundation.opengl.renderer.GLCanvas;
import com.oplus.gallery.photoeditor.gl.widget.GLRootView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class i86 implements GLRootView.i {
    @Override // com.oplus.gallery.photoeditor.gl.widget.GLRootView.i
    public final void a(GLCanvas gLCanvas) {
        ljk ljk;
        if (gLCanvas == null) {
            Object obj = ljk.c.c;
            return;
        }
        synchronized (ljk.c.c) {
            int hashCode = gLCanvas.hashCode();
            ArrayList arrayList = new ArrayList();
            for (ljk.c cVar : ljk.c.d.values()) {
                ljk.b bVar = cVar.f6805a;
                if (bVar != null && cVar.b == hashCode) {
                    WeakReference<ljk> weakReference = bVar.f6804a;
                    if (!(weakReference == null || (ljk = weakReference.get()) == null)) {
                        ljk.J();
                    }
                    arrayList.add(cVar);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ljk.c.d.remove(((ljk.c) it.next()).f6805a);
            }
        }
    }
}
