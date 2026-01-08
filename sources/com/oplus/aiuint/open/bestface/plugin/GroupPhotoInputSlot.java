package com.oplus.aiuint.open.bestface.plugin;

import android.graphics.Bitmap;
import android.util.Log;
import com.google.gson.Gson;
import com.oplus.aiuint.open.bestface.GroupPhotoOrientation;
import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.core.data.IBitmap;
import com.oplus.aiunit.vision.zr2;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GroupPhotoInputSlot.kt */
@SourceDebugExtension({"SMAP\nGroupPhotoInputSlot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupPhotoInputSlot.kt\ncom/oplus/aiuint/open/bestface/plugin/GroupPhotoInputSlot\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,136:1\n1864#2,3:137\n*S KotlinDebug\n*F\n+ 1 GroupPhotoInputSlot.kt\ncom/oplus/aiuint/open/bestface/plugin/GroupPhotoInputSlot\n*L\n113#1:137,3\n*E\n"})
/* loaded from: classes6.dex */
public final class GroupPhotoInputSlot extends BitmapInputSlot {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "GroupPhotoInputSlot";

    /* compiled from: GroupPhotoInputSlot.kt */
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public GroupPhotoInputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "aiContext");
    }

    public static /* synthetic */ void cluster$default(GroupPhotoInputSlot groupPhotoInputSlot, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        groupPhotoInputSlot.cluster(list, z);
    }

    private final void putActionEvent(String str) {
        putParam(GroupPhotoDetectorConstant.PARAM_ACTION_NAME, str);
    }

    private final void putParam(String str, String str2) {
        Log.d(TAG, "[putParam] AI SDK, paramName: " + str + " param: " + str2);
        setCustomParam(str, str2);
    }

    private final void setTargetMultiBitmap(List<GroupPhotoFace> list) {
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            GroupPhotoFace groupPhotoFace = (GroupPhotoFace) obj;
            Bitmap dstImage = groupPhotoFace.getDstImage();
            if (dstImage != null) {
                groupPhotoFace.setDstBitmapTag("dst_face_list[" + i + "]");
                getCustomParam().setParam(groupPhotoFace.getDstBitmapTag(), new IBitmap.Stub(dstImage) { // from class: com.oplus.aiuint.open.bestface.plugin.GroupPhotoInputSlot$setTargetMultiBitmap$1$1$1
                    public final /* synthetic */ Bitmap $this_apply;

                    {
                        this.$this_apply = r1;
                    }

                    @Override // com.oplus.aiunit.core.data.IBitmap
                    public Bitmap getBitmap() {
                        return this.$this_apply;
                    }
                });
            }
            Bitmap srcImage = groupPhotoFace.getSrcImage();
            if (srcImage != null) {
                groupPhotoFace.setSrcBitmapTag("src_face_list[" + i + "]");
                getCustomParam().setParam(groupPhotoFace.getSrcBitmapTag(), new IBitmap.Stub(srcImage) { // from class: com.oplus.aiuint.open.bestface.plugin.GroupPhotoInputSlot$setTargetMultiBitmap$1$2$1
                    public final /* synthetic */ Bitmap $this_apply;

                    {
                        this.$this_apply = r1;
                    }

                    @Override // com.oplus.aiunit.core.data.IBitmap
                    public Bitmap getBitmap() {
                        return this.$this_apply;
                    }
                });
            }
            i = i2;
        }
    }

    public final void cluster(List<GroupPhotoFeature> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "faceFeatureList");
        putActionEvent(GroupPhotoDetectorConstant.ACTION_FACE_CLUSTER);
        putParam(GroupPhotoDetectorConstant.PARAM_FACE_CLUSTER_DEBUG, String.valueOf(z));
        setJsonSource(new Gson().toJson(list));
        zr2.c("[cluster] AI SDK, jsonSource.length: ", getJsonSource().length(), TAG);
    }

    public final void detect(Bitmap bitmap, String str, String str2, GroupPhotoOrientation groupPhotoOrientation) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(str, "isBaseImage");
        Intrinsics.checkNotNullParameter(str2, "imageTag");
        Intrinsics.checkNotNullParameter(groupPhotoOrientation, "orientation");
        putActionEvent(GroupPhotoDetectorConstant.ACTION_FACE_DETECTOR);
        putParam(GroupPhotoDetectorConstant.PARAM_FACE_DETECTOR_IS_BASE, str);
        putParam(GroupPhotoDetectorConstant.PARAM_FACE_DETECTOR_IMG_TAG, str2);
        putParam(GroupPhotoDetectorConstant.PARAM_FACE_DETECTOR_ORIENTATION, String.valueOf(groupPhotoOrientation.getValue()));
        setValue(bitmap, false);
    }

    public final void getVersionCode() {
        putActionEvent(GroupPhotoDetectorConstant.ACTION_GET_VERSION_CODE);
    }

    public final void takeBestFace(List<GroupPhotoFace> list) {
        Intrinsics.checkNotNullParameter(list, "groupPhotoFaceList");
        putActionEvent(GroupPhotoDetectorConstant.ACTION_FACE_BEST_TAKE);
        setTargetMultiBitmap(list);
        setJsonSource(new Gson().toJson(list));
        zr2.c("[takeBestFace] AI SDK, jsonSource.length: ", getJsonSource().length(), TAG);
    }
}
