package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.albumsetpage.shortcutedit.bean.EditShortcutMyAlbumViewData;
import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutOpHelper.kt */
/* loaded from: classes8.dex */
public final class j76 extends Lambda implements Function1<CopyOnWriteArrayList<AlbumViewData>, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ EditShortcutMyAlbumViewData $newMyData;
    final /* synthetic */ EditGroupType $type;
    final /* synthetic */ k66 this$0;

    /* compiled from: EditShortcutOpHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "my add title.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j76(k66 k66, Context context, EditGroupType editGroupType, EditShortcutMyAlbumViewData editShortcutMyAlbumViewData) {
        super(1);
        this.this$0 = k66;
        this.$context = context;
        this.$type = editGroupType;
        this.$newMyData = editShortcutMyAlbumViewData;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(CopyOnWriteArrayList<AlbumViewData> copyOnWriteArrayList) {
        invoke(copyOnWriteArrayList);
        return Unit.INSTANCE;
    }

    public final void invoke(CopyOnWriteArrayList<AlbumViewData> copyOnWriteArrayList) {
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "myList");
        if (copyOnWriteArrayList.isEmpty()) {
            kg8.s("EditShortcutOperationHelper", 3, null, a.INSTANCE, 4);
            k66 k66 = this.this$0;
            Context context = this.$context;
            EditGroupType editGroupType = this.$type;
            k66.getClass();
            copyOnWriteArrayList.add(k66.a(k66.d(context, editGroupType), true, copyOnWriteArrayList.size(), this.$type));
            copyOnWriteArrayList.add(this.$newMyData);
            return;
        }
        copyOnWriteArrayList.add(1, this.$newMyData);
    }
}
