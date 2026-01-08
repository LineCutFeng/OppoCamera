package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.albumset.entry.MediaAlbumViewData;
import com.oplus.gallery.albumsetpage.allalbum.ui.g;
import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutOpHelper.kt */
/* loaded from: classes8.dex */
public final class k76 extends Lambda implements Function1<CopyOnWriteArrayList<AlbumViewData>, AlbumViewData> {
    final /* synthetic */ EditGroupType $type;
    final /* synthetic */ AlbumViewData $viewData;
    final /* synthetic */ k66 this$0;

    /* compiled from: EditShortcutOpHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ EditGroupType $type;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(EditGroupType editGroupType) {
            super(0);
            this.$type = editGroupType;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "replaceMediaViewData, list is null, type=" + this.$type;
        }
    }

    /* compiled from: EditShortcutOpHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "replaceMediaViewData, find remove index fail";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k76(k66 k66, EditGroupType editGroupType, AlbumViewData albumViewData) {
        super(1);
        this.this$0 = k66;
        this.$type = editGroupType;
        this.$viewData = albumViewData;
    }

    public final AlbumViewData invoke(CopyOnWriteArrayList<AlbumViewData> copyOnWriteArrayList) {
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "it");
        List<AlbumViewData> invoke = this.this$0.d.invoke(this.$type);
        List<AlbumViewData> list = invoke;
        if (list == null || list.isEmpty()) {
            kg8.s("EditShortcutOperationHelper", 3, null, new a(this.$type), 4);
            return null;
        }
        int size = invoke.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            AlbumViewData albumViewData = invoke.get(i);
            AlbumViewData albumViewData2 = this.$viewData;
            if (albumViewData2 != null && albumViewData.getAlbumId() == albumViewData2.getAlbumId()) {
                break;
            }
            i++;
        }
        if (i == -1) {
            kg8.s("EditShortcutOperationHelper", 3, null, b.INSTANCE, 4);
            return null;
        }
        AlbumViewData copy = invoke.get(i).copy();
        x76.j(copy, this.$type, false);
        if (copy instanceof MediaAlbumViewData) {
            thc thc = g.f;
            g.a.d((MediaAlbumViewData) copy, false);
        }
        copyOnWriteArrayList.set(i, copy);
        return copy;
    }
}
