package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwnerKt;
import com.meicam.sdk.NvsVideoFx;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.resource.room.entity.FilterEntity;
import com.oplus.gallery.videoeditorpage.video.business.filter.EditorFilterSubUIController;
import com.oplus.gallery.videoeditorpage.video.business.filter.EditorFilterSubUIController$initAdapter$1;
import com.oplus.tbluniformeditor.plugins.filter.data.Const;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditorFilterSubUIController.kt */
@SourceDebugExtension({"SMAP\nEditorFilterSubUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorFilterSubUIController.kt\ncom/oplus/gallery/videoeditorpage/video/business/filter/EditorFilterSubUIController$initData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,588:1\n1855#2,2:589\n*S KotlinDebug\n*F\n+ 1 EditorFilterSubUIController.kt\ncom/oplus/gallery/videoeditorpage/video/business/filter/EditorFilterSubUIController$initData$1\n*L\n186#1:589,2\n*E\n"})
/* loaded from: classes11.dex */
public final class fi6 extends Lambda implements Function1<List<? extends FilterEntity>, Unit> {
    final /* synthetic */ EditorFilterSubUIController this$0;

    /* compiled from: EditorFilterSubUIController.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.filter.EditorFilterSubUIController$initData$1$2", f = "EditorFilterSubUIController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes11.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EditorFilterSubUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(EditorFilterSubUIController editorFilterSubUIController, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = editorFilterSubUIController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        /* JADX INFO: finally extract failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MeicamVideoClipEffect meicamVideoClipEffect;
            String str;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ArrayList arrayList = this.this$0.H;
                String str2 = w08.f11505a;
                Intrinsics.checkNotNullParameter(arrayList, "filterEntities");
                dh6.b().getClass();
                upc upc = new upc();
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                int i = 3;
                if (context == null) {
                    kg8.j(3, "MeicamEditorEngine", "init context is null!");
                } else {
                    upc.r = context;
                    upc.q = dh6.b().f3268a;
                }
                dh6.b().getClass();
                MeicamTimeline meicamTimeline = new MeicamTimeline();
                meicamTimeline.setVideoSize(144, 144);
                meicamTimeline.setFps(30);
                upc.p0(meicamTimeline);
                upc.e0();
                spa appendVideoTrack = meicamTimeline.appendVideoTrack();
                brc m2 = appendVideoTrack.m2("assets:/filter/videoeditor_filter_default.png", "assets:/filter/videoeditor_filter_default.png", 1, false, 100, 144, 144, "assets:/filter/videoeditor_filter_default.png");
                boolean z = false;
                boolean e = bq4.e("feature_is_support_ipu_filter", false, 4);
                irc irc = dh6.b().d;
                File file = new File(w08.f11505a);
                if (!file.exists()) {
                    kg8.b("FilterThumbnailUtil", 3, "addFilterToIcon: create filterThumbnail FilePath");
                    if (!file.mkdir()) {
                        kg8.l("FilterThumbnailUtil", 3, "addFilterToIcon: failed to mkdir!", null);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    FilterEntity filterEntity = (FilterEntity) it.next();
                    kg8.b("FilterThumbnailUtil", i, "[addFilterToIcon] filterEntity: " + filterEntity);
                    String zhName = filterEntity.getZhName();
                    if (zhName == null || zhName.length() == 0) {
                        z = true;
                    }
                    if (!z) {
                        BaseVideoClipEffect baseVideoClipEffect = irc.f5613a.get(Const.NVE_INDEX_FX_LUT);
                        if (baseVideoClipEffect == null) {
                            meicamVideoClipEffect = new MeicamVideoClipEffect(Const.NVE_INDEX_FX_LUT, 1);
                        } else {
                            meicamVideoClipEffect = ((MeicamVideoClipEffect) baseVideoClipEffect).clone();
                        }
                        NvsVideoFx c1 = m2.c1(meicamVideoClipEffect);
                        if (c1 != null) {
                            Intrinsics.checkNotNull(c1);
                            c1.setStringVal(Const.NVE_KEY_LUT_PATH, filterEntity.getFilePath());
                            c1.setFloatVal("Intensity", 1.0d);
                            Bitmap grabImageFromTimeline = meicamTimeline.grabImageFromTimeline(50, 144);
                            if (e) {
                                str = "ipu_";
                            } else {
                                str = "local_";
                            }
                            String filePath = filterEntity.getFilePath();
                            Intrinsics.checkNotNullExpressionValue(filePath, "getFilePath(...)");
                            String str3 = File.separator;
                            Intrinsics.checkNotNullExpressionValue(str3, "separator");
                            Intrinsics.checkNotNull(grabImageFromTimeline);
                            StringBuilder a2 = wdo.a(str);
                            a2.append(filterEntity.getType());
                            a2.append('_');
                            a2.append(filterEntity.getZhName());
                            a2.append('_');
                            a2.append((String) CollectionsKt.last((List<? extends Object>) StringsKt__StringsKt.split$default(filePath, new String[]{str3}, false, 0, 6, (Object) null)));
                            a2.append(".jpg");
                            File file2 = new File(file, a2.toString());
                            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
                            Intrinsics.checkNotNullParameter(grabImageFromTimeline, "<this>");
                            Intrinsics.checkNotNullParameter(file2, BusinessConstants.AI_RECALL_RESOURCE_FILE);
                            Intrinsics.checkNotNullParameter(compressFormat, "format");
                            File parentFile = file2.getParentFile();
                            if (parentFile != null) {
                                parentFile.mkdirs();
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream(file2);
                            try {
                                if (grabImageFromTimeline.getConfig() == Bitmap.Config.ALPHA_8) {
                                    ihe.f5501a.getClass();
                                    ihe.b(grabImageFromTimeline, fileOutputStream);
                                } else {
                                    grabImageFromTimeline.compress(compressFormat, 95, fileOutputStream);
                                }
                                CloseableKt.closeFinally(fileOutputStream, null);
                                m2.Q(meicamVideoClipEffect);
                            } finally {
                                try {
                                    throw th;
                                } catch (Throwable th) {
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                    i = 3;
                    z = false;
                }
                appendVideoTrack.V3();
                upc.C0();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fi6(EditorFilterSubUIController editorFilterSubUIController) {
        super(1);
        this.this$0 = editorFilterSubUIController;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends FilterEntity> list) {
        invoke(list);
        return Unit.INSTANCE;
    }

    public final void invoke(List<? extends FilterEntity> list) {
        if (!this.this$0.H.isEmpty()) {
            return;
        }
        if (list.isEmpty()) {
            kg8.l("EditorFilterSubUIController", 3, "[initData] filterData is empty", null);
            return;
        }
        kg8.b("EditorFilterSubUIController", 3, "[initData] filterData size: " + list.size());
        Intrinsics.checkNotNull(list);
        EditorFilterSubUIController editorFilterSubUIController = this.this$0;
        for (FilterEntity filterEntity : list) {
            editorFilterSubUIController.O.add(new sl6(0, false, false, false, filterEntity.getIcon(), filterEntity.getFilterName(), 0, 0, null, null, 0, false, false, false, false, false, false, 0.0f, null, 0, 0.0f, filterEntity.getType(), null, null, 14680015, null));
        }
        this.this$0.H.addAll(list);
        EditorFilterSubUIController editorFilterSubUIController2 = this.this$0;
        EditorFilterSubUIController$initAdapter$1 editorFilterSubUIController$initAdapter$1 = editorFilterSubUIController2.F;
        if (editorFilterSubUIController$initAdapter$1 != null) {
            editorFilterSubUIController$initAdapter$1.O(editorFilterSubUIController2.O);
        }
        ArrayList arrayList = editorFilterSubUIController2.H;
        int size = arrayList.size();
        boolean z = false;
        if (size > 0) {
            float[] fArr = new float[size];
            editorFilterSubUIController2.C = fArr;
            for (int i = 0; i < size; i++) {
                fArr[i] = 1.0f;
            }
        }
        EditorFilterSubUIController.c cVar = editorFilterSubUIController2.B;
        if (!TextUtils.isEmpty(cVar.c)) {
            int size2 = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size2) {
                    break;
                }
                String filePath = ((FilterEntity) arrayList.get(i2)).getFilePath();
                if (!TextUtils.isEmpty(filePath)) {
                    String str = cVar.c;
                    Intrinsics.checkNotNull(filePath);
                    if (StringsKt__StringsKt.contains$default(str, filePath, false, 2, (Object) null)) {
                        cVar.f15742a = i2;
                        editorFilterSubUIController2.p0(cVar.b);
                        break;
                    }
                }
                i2++;
            }
        }
        editorFilterSubUIController2.q0(cVar.f15742a);
        int i3 = cVar.f15742a;
        EditorLinearListView editorLinearListView = editorFilterSubUIController2.G;
        if (editorLinearListView != null) {
            editorLinearListView.setKeepFocusItemPosition(i3);
        }
        EditorLinearListView editorLinearListView2 = editorFilterSubUIController2.G;
        if (editorLinearListView2 != null) {
            editorLinearListView2.scrollToPosition(i3);
        }
        EditorFilterSubUIController$initAdapter$1 editorFilterSubUIController$initAdapter$12 = editorFilterSubUIController2.F;
        if (editorFilterSubUIController$initAdapter$12 != null) {
            editorFilterSubUIController$initAdapter$12.L(cVar.f15742a);
        }
        if (bi8.f2380a) {
            z = ((Boolean) ci8.k3.getValue()).booleanValue();
        }
        if (z) {
            kg8.b("EditorFilterSubUIController", 3, "[initData] addFilterToIcon");
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.this$0), Dispatchers.getIO(), null, new a(this.this$0, null), 2, null);
        }
    }
}
