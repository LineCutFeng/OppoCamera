package com.oplus.gallery.videoeditorpage.resource.manager.filter;

import android.content.Context;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.zt4;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.resource.room.entity.FilterEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: FilterManager.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004J\u0006\u0010\u0015\u001a\u00020\u0010J\b\u0010\u0016\u001a\u00020\bH\u0002J\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0018J \u0010\u0019\u001a\u00020\u00102\u0018\u0010\u001a\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0018\u0012\u0004\u0012\u00020\u00100\u001bJ\u0006\u0010\u001c\u001a\u00020\u0010R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/manager/filter/FilterManager;", "", "()V", "NONE_FILTER_FILE_PATH", "", "TAG", "filterCaches", "", "Lcom/oplus/gallery/videoeditorpage/resource/room/entity/FilterEntity;", "filterProcessor", "Lcom/oplus/gallery/videoeditorpage/resource/manager/filter/FilterProcessor;", "getFilterProcessor", "()Lcom/oplus/gallery/videoeditorpage/resource/manager/filter/FilterProcessor;", "filterProcessor$delegate", "Lkotlin/Lazy;", "checkMultiFilter", "", "effect", "Lcom/oplus/gallery/videoeditorpage/abilities/editengine/meicam/effect/custom/MeicamClipMultiFilterEffect;", "filePath", "srcFilePath", IndexProtocol.METHOD_CLEAR, "createNoneFilter", "getFilterCaches", "", "getResourceLists", Constants.METHOD_CALLBACK, "Lkotlin/Function1;", "refreshFilterCache", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFilterManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterManager.kt\ncom/oplus/gallery/videoeditorpage/resource/manager/filter/FilterManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,138:1\n1#2:139\n*E\n"})
/* loaded from: classes11.dex */
public final class FilterManager {
    public static final String NONE_FILTER_FILE_PATH = "noneFilePath";
    private static final String TAG = "FilterManager";
    public static final FilterManager INSTANCE = new FilterManager();
    private static final List<FilterEntity> filterCaches = new ArrayList();
    private static final Lazy filterProcessor$delegate = LazyKt.lazy(FilterManager$filterProcessor$2.INSTANCE);

    private FilterManager() {
    }

    /* access modifiers changed from: private */
    public final FilterEntity createNoneFilter() {
        FilterEntity filterEntity = new FilterEntity();
        filterEntity.setFilePath(NONE_FILTER_FILE_PATH);
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        filterEntity.setFilterName(context.getResources().getString(R$string.videoeditor_editor_text_none));
        filterEntity.setIcon(R$drawable.videoeditor_filter_none);
        return filterEntity;
    }

    /* access modifiers changed from: private */
    public final FilterProcessor getFilterProcessor() {
        return (FilterProcessor) filterProcessor$delegate.getValue();
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0046  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void checkMultiFilter(com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiFilterEffect r2, java.lang.String r3, java.lang.String r4) {
        /*
            r1 = this;
            java.lang.String r1 = "effect"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
            java.lang.String r1 = "filePath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            com.oplus.gallery.videoeditorpage.resource.manager.filter.FilterProcessor$Companion r1 = com.oplus.gallery.videoeditorpage.resource.manager.filter.FilterProcessor.Companion
            java.lang.String r0 = "800t.bin"
            java.lang.String r0 = r1.getIpuFilterFilePath(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L_0x0059
            if (r4 == 0) goto L_0x0035
            com.oplus.aiunit.vision.tgn$a r3 = com.oplus.aiunit.vision.tgn.e
            com.oplus.aiunit.vision.tgn r3 = r3.a()
            com.oplus.aiunit.vision.egn r3 = r3.e(r4)
            if (r3 == 0) goto L_0x002d
            int r3 = r3.c
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L_0x002e
        L_0x002d:
            r3 = 0
        L_0x002e:
            if (r3 == 0) goto L_0x0035
            int r3 = r3.intValue()
            goto L_0x0036
        L_0x0035:
            r3 = 0
        L_0x0036:
            boolean r3 = com.oplus.aiunit.vision.ikn.d(r3)
            if (r3 == 0) goto L_0x0046
            java.lang.String r3 = "800t_hdr.bin"
            java.lang.String r4 = r1.getIpuFilterFilePath(r3)
            r2.setMultiFilePath(r3, r4)
            goto L_0x004f
        L_0x0046:
            java.lang.String r3 = "800t_sdr.bin"
            java.lang.String r4 = r1.getIpuFilterFilePath(r3)
            r2.setMultiFilePath(r3, r4)
        L_0x004f:
            java.lang.String r3 = "800t_blues.bin"
            java.lang.String r1 = r1.getIpuFilterFilePath(r3)
            r2.setMultiFilePath(r3, r1)
            goto L_0x0065
        L_0x0059:
            java.lang.String r1 = r2.getName()
            java.lang.String r4 = "getName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            r2.setMultiFilePath(r1, r3)
        L_0x0065:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.resource.manager.filter.FilterManager.checkMultiFilter(com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiFilterEffect, java.lang.String, java.lang.String):void");
    }

    public final void clear() {
        synchronized (this) {
            filterCaches.clear();
            kg8.b(TAG, 3, "[clear] filterCaches is clear");
            Unit unit = Unit.INSTANCE;
        }
    }

    public final List<FilterEntity> getFilterCaches() {
        return filterCaches;
    }

    public final void getResourceLists(Function1<? super List<? extends FilterEntity>, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        List<FilterEntity> list = filterCaches;
        if (list.isEmpty()) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new FilterManager$getResourceLists$1(function1, null), 2, null);
            return;
        }
        kg8.b(TAG, 3, "[getResourceLists] return filterCaches size: " + list.size());
        function1.invoke(list);
    }

    public final void refreshFilterCache() {
        getResourceLists(FilterManager$refreshFilterCache$1.INSTANCE);
    }
}
