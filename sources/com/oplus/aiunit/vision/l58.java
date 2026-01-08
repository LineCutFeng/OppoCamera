package com.oplus.aiunit.vision;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: FragmentState.kt */
/* loaded from: classes8.dex */
public final class l58 {

    /* renamed from: a  reason: collision with root package name */
    public final FragmentManager f6624a;
    public final Map<String, l58> b;
    public String d;
    public String e;
    public final ArrayList c = new ArrayList();
    public boolean f = true;

    public l58(FragmentManager fragmentManager, HashMap hashMap) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fm");
        Intrinsics.checkNotNullParameter(hashMap, "stateMap");
        this.f6624a = fragmentManager;
        this.b = hashMap;
    }

    public final void a(Lifecycle.State state, String str) {
        Fragment findFragmentByTag;
        if (this.f) {
            this.f = false;
            if ((str == null || !Intrinsics.areEqual(str, this.d)) && (findFragmentByTag = this.f6624a.findFragmentByTag(this.d)) != null) {
                LifecycleOwnerKt.getLifecycleScope(findFragmentByTag).launchWhenCreated(new k58(findFragmentByTag, this.f6624a, new ArrayList(this.c), this, state, str, null));
            }
            this.f = true;
        }
    }

    public final void b() {
        l58 l58;
        StringBuilder sb = new StringBuilder("removeParent: tag: ");
        sb.append(this.d);
        sb.append(", parentTag:");
        zr2.e(sb, this.e, "FragmentState", null);
        String str = this.e;
        Map<String, l58> map = this.b;
        if (!(str == null || (l58 = map.get(str)) == null)) {
            TypeIntrinsics.asMutableCollection(l58.c).remove(this.d);
            l58.a(Lifecycle.State.RESUMED, null);
        }
        Fragment findFragmentByTag = this.f6624a.findFragmentByTag(this.d);
        if (findFragmentByTag != null) {
            Lifecycle.State currentState = findFragmentByTag.getLifecycle().getCurrentState();
            Lifecycle.State state = Lifecycle.State.STARTED;
            if (currentState.compareTo(state) > 0) {
                a(state, null);
            }
        }
        if (Intrinsics.areEqual(map.get(this.d), this)) {
            TypeIntrinsics.asMutableMap(map).remove(this.d);
        }
    }

    public final void c(String str, Lifecycle.State state, String str2, Lifecycle.State state2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(state, "thisLifecycleState");
        Intrinsics.checkNotNullParameter(state2, "parentLifecycleState");
        this.d = str;
        kg8.e("FragmentState", "setParent: this : " + this + ", parent : " + str2 + ", parentLevel: " + state2 + ", thisLevel : " + state, null);
        Map<String, l58> map = this.b;
        l58 l58 = map.get(str2);
        if (l58 != null) {
            this.e = str2;
            ArrayList arrayList = l58.c;
            arrayList.remove(str);
            l58.a(state2, null);
            arrayList.add(str);
        }
        map.put(str, this);
        a(state, null);
    }

    public final String toString() {
        return vdo.a(new StringBuilder("FragmentState(tag='"), this.d, "')");
    }
}
