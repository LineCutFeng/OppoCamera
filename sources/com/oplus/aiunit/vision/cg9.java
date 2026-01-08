package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.aiunit.vision.mhh;
import com.oplus.aiunit.vision.wsk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: GroupedLinkedMap.java */
/* loaded from: classes10.dex */
public final class cg9<K extends mhh, V> {

    /* renamed from: a  reason: collision with root package name */
    public final a<K, V> f2784a = new a<>();
    public final HashMap b = new HashMap();
    public final HashSet c = new HashSet();

    /* compiled from: GroupedLinkedMap.java */
    /* loaded from: classes10.dex */
    public static class a<K, V> {

        /* renamed from: a  reason: collision with root package name */
        public final K f2785a;
        public ArrayList b;
        public a<K, V> c;
        public a<K, V> d;

        public a() {
            this(null);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.aiunit.vision.wsk$b */
        /* JADX WARN: Multi-variable type inference failed */
        public a(wsk.b bVar) {
            this.d = this;
            this.c = this;
            this.f2785a = bVar;
        }
    }

    @NonNull
    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        a<K, V> aVar = this.f2784a;
        a aVar2 = aVar.c;
        boolean z = false;
        while (!aVar2.equals(aVar)) {
            sb.append('{');
            sb.append(aVar2.f2785a);
            sb.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
            ArrayList arrayList = aVar2.b;
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            sb.append(i);
            sb.append("}, ");
            aVar2 = aVar2.c;
            z = true;
        }
        if (z) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }
}
