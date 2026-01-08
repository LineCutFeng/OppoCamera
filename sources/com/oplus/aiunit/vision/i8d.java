package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.gxc;
import com.oplus.gallery.business_lib.menuoperation.MoveAlbumAction$OperationType;
import com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MoveAlbumOperation.kt */
@SourceDebugExtension({"SMAP\nMoveAlbumOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoveAlbumOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/MoveAlbumOperation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,132:1\n1#2:133\n*E\n"})
/* loaded from: classes8.dex */
public final class i8d extends gxc<Unit> {
    public AlbumMovable j;
    public List<fue> i = CollectionsKt.emptyList();
    public MoveAlbumAction$OperationType k = MoveAlbumAction$OperationType.MOVE_TO_SIDEPANE;

    /* compiled from: MoveAlbumOperation.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5389a;

        static {
            int[] iArr = new int[MoveAlbumAction$OperationType.values().length];
            try {
                iArr[MoveAlbumAction$OperationType.MOVE_TO_SIDEPANE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MoveAlbumAction$OperationType.MOVE_OUT_SHORTCUT_ALBUMSET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MoveAlbumAction$OperationType.MOVE_IN_SHORTCUT_ALBUM_SET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f5389a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i8d(HashMap hashMap, Function2 function2) {
        super(false, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map c() {
        MoveAlbumAction$OperationType moveAlbumAction$OperationType;
        HashMap hashMap = new HashMap();
        Object obj = this.b.get("operation_type");
        String str = null;
        if (obj instanceof MoveAlbumAction$OperationType) {
            moveAlbumAction$OperationType = (MoveAlbumAction$OperationType) obj;
        } else {
            moveAlbumAction$OperationType = null;
        }
        if (moveAlbumAction$OperationType != null) {
            str = moveAlbumAction$OperationType.toString();
        }
        hashMap.put("move_album_type", str);
        return hashMap;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        MoveAlbumAction$OperationType moveAlbumAction$OperationType;
        Object obj = this.b.get("operation_type");
        if (obj instanceof MoveAlbumAction$OperationType) {
            moveAlbumAction$OperationType = (MoveAlbumAction$OperationType) obj;
        } else {
            moveAlbumAction$OperationType = null;
        }
        if (moveAlbumAction$OperationType == null) {
            return "move_to_other_album";
        }
        int i = a.f5389a[moveAlbumAction$OperationType.ordinal()];
        if (i == 1) {
            return "move_to_side_pane";
        }
        if (i == 2) {
            return "move_out_shortcut";
        }
        if (i == 3) {
            return "move_in_shortcut";
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        List<fue> list;
        Unit unit;
        AlbumMovable albumMovable;
        Unit unit2;
        MoveAlbumAction$OperationType moveAlbumAction$OperationType;
        Unit unit3;
        Map<String, Object> map = this.b;
        Object obj = map.get("album_index_list");
        if (obj instanceof List) {
            list = (List) obj;
        } else {
            list = null;
        }
        if (list == null || !(!list.isEmpty())) {
            unit = null;
        } else {
            this.i = list;
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            gxc.m(this, "result_error_no_data", null, wv4.a("MoveAlbumOperation", "onCheckAndPrepare, albumSet indexList is null", null, "failed_param_no_data", "albumSet indexList is null"), false, 10);
            return false;
        }
        Object obj2 = map.get("album_movable");
        if (obj2 instanceof AlbumMovable) {
            albumMovable = (AlbumMovable) obj2;
        } else {
            albumMovable = null;
        }
        if (albumMovable != null) {
            this.j = albumMovable;
            unit2 = Unit.INSTANCE;
        } else {
            unit2 = null;
        }
        if (unit2 == null) {
            gxc.m(this, "result_error_no_data", null, wv4.a("MoveAlbumOperation", "onCheckAndPrepare, albumSet albumMovable is null", null, "failed_param_no_data", "albumSet albumMovable is null"), false, 10);
            return false;
        }
        Object obj3 = map.get("operation_type");
        if (obj3 instanceof MoveAlbumAction$OperationType) {
            moveAlbumAction$OperationType = (MoveAlbumAction$OperationType) obj3;
        } else {
            moveAlbumAction$OperationType = null;
        }
        if (moveAlbumAction$OperationType != null) {
            this.k = moveAlbumAction$OperationType;
            unit3 = Unit.INSTANCE;
        } else {
            unit3 = null;
        }
        if (unit3 != null) {
            return true;
        }
        gxc.m(this, "result_error_no_data", null, new gxc.c("failed_param_no_data", "operation type is null"), false, 10);
        kg8.o("MoveAlbumOperation", "onCheckAndPrepare, operation type is null", null);
        return false;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        kg8.e("MoveAlbumOperation", "onRun start, size:" + this.i.size(), null);
        AlbumMovable albumMovable = this.j;
        if (albumMovable != null) {
            int i = a.f5389a[this.k.ordinal()];
            if (i == 1) {
                albumMovable.moveInSidePane(this.i);
            } else if (i == 2) {
                albumMovable.moveOutShortcutAlbumSet(this.i);
            } else if (i == 3) {
                albumMovable.moveInShortcutAlbumSet(this.i);
            }
            this.e.post(new wn4(this, 3));
        } else {
            gxc.m(this, "result_error_no_data", null, wv4.a("MoveAlbumOperation", "onRun, albumSet model is invalid", null, "failed_process_data_invalid", "albumSet model is invalid"), false, 10);
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
