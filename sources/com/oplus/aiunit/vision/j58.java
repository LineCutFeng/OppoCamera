package com.oplus.aiunit.vision;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import com.oplus.aiunit.vision.uaa;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.base.StackEntry;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.ListIterator;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FragmentStack.kt */
@SourceDebugExtension({"SMAP\nFragmentStack.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentStack.kt\ncom/oplus/gallery/basebiz/uikit/fragment/base/FragmentStack\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,232:1\n1#2:233\n30#3,8:234\n1855#4,2:242\n*S KotlinDebug\n*F\n+ 1 FragmentStack.kt\ncom/oplus/gallery/basebiz/uikit/fragment/base/FragmentStack\n*L\n75#1:234,8\n189#1:242,2\n*E\n"})
/* loaded from: classes8.dex */
public final class j58 implements uaa {

    /* renamed from: a  reason: collision with root package name */
    public final FragmentManager f5755a;
    public final HashMap<String, l58> b = new HashMap<>();
    public final LinkedList<StackEntry> c = new LinkedList<>();

    public j58(FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "manager");
        this.f5755a = fragmentManager;
    }

    public final synchronized boolean a(boolean z, boolean z2) {
        boolean z3;
        Object obj;
        StackEntry peekLast = this.c.peekLast();
        if (peekLast != null) {
            kg8.e("FragmentStack", "popInner: pop fragment: " + peekLast + ",size=" + this.c.size() + ",immediately=" + z2 + " onlyPop=" + z + " current: " + this.c.peekLast(), null);
            z3 = true;
            if (!z) {
                Result.Companion companion = Result.Companion;
                if (z2) {
                    obj = Boolean.valueOf(this.f5755a.popBackStackImmediate(peekLast.getTag(), 1));
                } else {
                    this.f5755a.popBackStack(peekLast.getTag(), 1);
                    obj = Unit.INSTANCE;
                }
                Object r6 = Result.m99constructorimpl(obj);
                Throwable r7 = Result.m102exceptionOrNullimpl(r6);
                if (r7 != null) {
                    kg8.o("FragmentStack", "popInner: ", r7);
                }
                if (Result.m106isSuccessimpl(r6)) {
                    this.c.pollLast();
                }
            } else {
                this.c.pollLast();
            }
        } else {
            kg8.e("FragmentStack", "popInner: stack size is 0", null);
            z3 = false;
        }
        return z3;
    }

    @Override // com.oplus.aiunit.vision.uaa
    public final synchronized StackEntry c(int i) {
        StackEntry stackEntry;
        boolean z = true;
        int size = (this.c.size() - i) - 1;
        if (size < 0 || size >= this.c.size()) {
            z = false;
        }
        if (z) {
            stackEntry = this.c.get(size);
        } else {
            stackEntry = null;
        }
        kg8.e("FragmentStack", "peek: size=" + this.c.size() + " realIndex=" + size + " index=" + i + ", entry: " + stackEntry, null);
        return stackEntry;
    }

    @Override // com.oplus.aiunit.vision.uaa
    public final synchronized HashMap<String, l58> d() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.uaa
    public final synchronized int j() {
        return this.c.size();
    }

    @Override // com.oplus.aiunit.vision.uaa
    public final synchronized StackEntry o(String str) {
        StackEntry stackEntry;
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        LinkedList<StackEntry> linkedList = this.c;
        ListIterator<StackEntry> listIterator = linkedList.listIterator(linkedList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                stackEntry = null;
                break;
            }
            stackEntry = listIterator.previous();
            if (Intrinsics.areEqual(stackEntry.getTag(), str)) {
                break;
            }
        }
        return stackEntry;
    }

    @Override // com.oplus.aiunit.vision.uaa
    public final boolean p(int i, boolean z, String str, boolean z2) {
        String str2;
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        s6o.a();
        kg8.e("FragmentStack", "pop: tag: " + str + ", flag: " + i, null);
        if (this.f5755a.isDestroyed()) {
            kg8.e("FragmentStack", "pop: is destroyed. cannot exec pop.", null);
            return false;
        } else if (o(str) != null) {
            while (true) {
                LinkedList<StackEntry> linkedList = this.c;
                if (!(!linkedList.isEmpty())) {
                    break;
                }
                StackEntry peekLast = linkedList.peekLast();
                if (peekLast != null) {
                    str2 = peekLast.getTag();
                } else {
                    str2 = null;
                }
                if (!Intrinsics.areEqual(str2, str)) {
                    if (!a(z, z2)) {
                        break;
                    }
                } else if (i == 1) {
                    a(z, z2);
                }
            }
            return true;
        } else {
            kg8.e("FragmentStack", "pop: stack size is 0", null);
            return false;
        }
    }

    @Override // com.oplus.aiunit.vision.uaa
    public final synchronized void s(StackEntry stackEntry) {
        BaseFragment fragment;
        Intrinsics.checkNotNullParameter(stackEntry, "stackEntry");
        s6o.a();
        StackEntry c = c(0);
        this.c.add(stackEntry);
        kg8.e("FragmentStack", "push:size=" + this.c.size() + " top=" + c + " add=" + stackEntry, null);
        FragmentTransaction beginTransaction = this.f5755a.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(beginTransaction, "beginTransaction()");
        if (!(c == null || (fragment = c.getFragment(this.f5755a)) == null)) {
            beginTransaction.setMaxLifecycle(fragment, Lifecycle.State.STARTED);
        }
        beginTransaction.commitAllowingStateLoss();
    }

    @Override // com.oplus.aiunit.vision.uaa
    public final synchronized boolean u(int i, String str) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        return uaa.a.b(this, str, i, false, false, 8);
    }
}
