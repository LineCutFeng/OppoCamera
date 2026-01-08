package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.w7b;
import java.util.ArrayList;

/* compiled from: Scalpel.java */
/* loaded from: classes11.dex */
public final class tdj<T, R> {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList<w7b<T, R>> f10303a = new ArrayList<>();
    public a<T, R> b = null;

    /* compiled from: Scalpel.java */
    /* loaded from: classes11.dex */
    public interface a<T, R> {
        String a(ix2 ix2);
    }

    /* compiled from: Scalpel.java */
    /* loaded from: classes11.dex */
    public class b implements w7b.a<T, R> {

        /* renamed from: a  reason: collision with root package name */
        public final ArrayList<w7b<T, R>> f10304a;
        public final int b;
        public final T c;

        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: com.oplus.aiunit.vision.ix2 */
        /* JADX WARN: Multi-variable type inference failed */
        public b(ArrayList arrayList, int i, ix2 ix2) {
            this.f10304a = arrayList;
            this.b = i;
            this.c = ix2;
        }

        public final Object a(ix2 ix2) {
            ArrayList<w7b<T, R>> arrayList = this.f10304a;
            int size = arrayList.size();
            tdj tdj = tdj.this;
            int i = this.b;
            if (i < size) {
                return arrayList.get(i).a(new b(arrayList, i + 1, ix2));
            }
            a<T, R> aVar = tdj.b;
            if (aVar != null) {
                return aVar.a(ix2);
            }
            return null;
        }
    }
}
