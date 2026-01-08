package com.oplus.aiunit.vision;

import android.view.KeyEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: KeyEventSource.kt */
/* loaded from: classes8.dex */
public final class q24 {

    /* renamed from: a  reason: collision with root package name */
    public View f8784a;
    public final a b = new a();

    /* compiled from: KeyEventSource.kt */
    @SourceDebugExtension({"SMAP\nKeyEventSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeyEventSource.kt\ncom/oplus/gallery/cobox/systemdependencies/input/CoBoxKeyEventSource$EventDispatcher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,160:1\n1855#2,2:161\n1855#2,2:163\n1855#2,2:165\n*S KotlinDebug\n*F\n+ 1 KeyEventSource.kt\ncom/oplus/gallery/cobox/systemdependencies/input/CoBoxKeyEventSource$EventDispatcher\n*L\n132#1:161,2\n137#1:163,2\n153#1:165,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a implements View.OnKeyListener {

        /* renamed from: a  reason: collision with root package name */
        public final LinkedHashSet f8785a = new LinkedHashSet();
        public final LinkedHashSet b = new LinkedHashSet();
        public final LinkedHashSet c = new LinkedHashSet();

        @Override // android.view.View.OnKeyListener
        public final boolean onKey(View view, int i, KeyEvent keyEvent) {
            Intrinsics.checkNotNullParameter(view, "v");
            Intrinsics.checkNotNullParameter(keyEvent, NotificationCompat.CATEGORY_EVENT);
            synchronized (this.b) {
                synchronized (this.c) {
                    for (oeb oeb : this.b) {
                        this.c.remove(oeb);
                    }
                    Unit unit = Unit.INSTANCE;
                }
                synchronized (this.c) {
                    for (oeb oeb2 : this.b) {
                        this.f8785a.remove(oeb2);
                    }
                    Unit unit2 = Unit.INSTANCE;
                }
                this.b.clear();
            }
            synchronized (this.f8785a) {
                synchronized (this.c) {
                    this.c.addAll(this.f8785a);
                }
                this.f8785a.clear();
            }
            for (oeb oeb3 : this.c) {
            }
            return false;
        }
    }
}
