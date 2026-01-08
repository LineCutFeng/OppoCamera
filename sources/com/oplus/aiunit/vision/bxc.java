package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MenuItemViewUpdater.kt */
@SourceDebugExtension({"SMAP\nMenuItemViewUpdater.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuItemViewUpdater.kt\ncom/oplus/gallery/photoeditor/editingvvm/menu/updater/MenuItemViewUpdater\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,57:1\n350#2,7:58\n*S KotlinDebug\n*F\n+ 1 MenuItemViewUpdater.kt\ncom/oplus/gallery/photoeditor/editingvvm/menu/updater/MenuItemViewUpdater\n*L\n46#1:58,7\n*E\n"})
/* loaded from: classes10.dex */
public abstract class bxc {

    /* renamed from: a  reason: collision with root package name */
    public final EditorMenuAdapter<sl6> f2575a;
    public final int b;

    /* compiled from: MenuItemViewUpdater.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ int $position;
        final /* synthetic */ bxc this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(bxc bxc, int i) {
            super(0);
            this.this$0 = bxc;
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.f2575a.notifyItemChanged(this.$position);
        }
    }

    public bxc(EditorMenuAdapter<sl6> editorMenuAdapter, int i) {
        Intrinsics.checkNotNullParameter(editorMenuAdapter, "adapter");
        this.f2575a = editorMenuAdapter;
        this.b = i;
    }

    public abstract String b();

    public abstract void c();

    public abstract void d();

    public final void e(Function1<? super sl6, Unit> function1) {
        boolean z;
        Intrinsics.checkNotNullParameter(function1, TrackHelper.KEY_ACTION_NAME);
        EditorMenuAdapter<sl6> editorMenuAdapter = this.f2575a;
        List<T> list = editorMenuAdapter.c;
        Intrinsics.checkNotNullExpressionValue(list, "getData(...)");
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (((sl6) it.next()).getViewId() == this.b) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                break;
            }
            i++;
        }
        if (i < 0) {
            kg8.K(b(), "updateView not find!", null);
            return;
        }
        Object obj = editorMenuAdapter.c.get(i);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        function1.invoke((sl6) obj);
        fw4.b(y41.f12395a, new a(this, i));
    }
}
