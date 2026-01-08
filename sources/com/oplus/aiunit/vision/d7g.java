package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.NodeType;
import com.oplus.tbluniformeditor.plugins.imagereplace.constvalue.Const;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: PhotoMenuEditActionRule.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuEditActionRule", f = "PhotoMenuEditActionRule.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7}, l = {Const.CODE_INVALID_INPUT_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, NodeType.E_STREET_ARROW, 1240, 1244, 1261, 1262, 1267, 1269, 1295}, m = "doPrepareEditImageParam", n = {"this", "mediaItem", "onDone", "preThumbnail", "positionStrategy", "invoker", "editSkill", "hdrImageContent", "isCallFromXDRDialog", "startTime", "isEditCShot", "this", "mediaItem", "onDone", "positionStrategy", "invoker", "editSkill", "hdrImageContent", "thumbnail", "contentDisplayRect", "colorSpace", "extras", "isCallFromXDRDialog", "startTime", "isEditCShot", "isSupportLossLessCache", "this", "mediaItem", "onDone", "positionStrategy", "invoker", "editSkill", "hdrImageContent", "thumbnail", "contentDisplayRect", "colorSpace", "extras", "isCallFromXDRDialog", "startTime", "isEditCShot", "isSupportLossLessCache", "this", "mediaItem", "onDone", "positionStrategy", "invoker", "editSkill", "hdrImageContent", "thumbnail", "contentDisplayRect", "colorSpace", "extras", "isCallFromXDRDialog", "startTime", "isEditCShot", "isSupportLossLessCache", "this", "mediaItem", "onDone", "positionStrategy", "invoker", "editSkill", "hdrImageContent", "thumbnail", "contentDisplayRect", "colorSpace", "extras", "isCallFromXDRDialog", "startTime", "isEditCShot", "isSupportLossLessCache", "this", "mediaItem", "onDone", "positionStrategy", "invoker", "editSkill", "hdrImageContent", "thumbnail", "contentDisplayRect", "colorSpace", "extras", "isCallFromXDRDialog", "startTime", "isEditCShot", "isSupportLossLessCache", "this", "mediaItem", "onDone", "positionStrategy", "invoker", "editSkill", "hdrImageContent", "thumbnail", "contentDisplayRect", "colorSpace", "extras", "isCallFromXDRDialog", "startTime", "isEditCShot", "isSupportLossLessCache", "this", "mediaItem", "onDone", "positionStrategy", "invoker", "editSkill", "hdrImageContent", "thumbnail", "contentDisplayRect", "colorSpace", "extras", "isCallFromXDRDialog", "startTime", "isEditCShot", "isSupportLossLessCache"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "Z$0", "J$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "Z$0", "J$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "Z$0", "J$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "Z$0", "J$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "Z$0", "J$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "Z$0", "J$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "Z$0", "J$0", "I$0", "I$1"})
/* loaded from: classes8.dex */
public final class d7g extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ x6g this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d7g(x6g x6g, Continuation<? super d7g> continuation) {
        super(continuation);
        this.this$0 = x6g;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return x6g.r(this.this$0, null, null, null, false, this);
    }
}
