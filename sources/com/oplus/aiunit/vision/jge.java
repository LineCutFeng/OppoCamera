package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.MainThread;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import com.oplus.gallery.videoeditorpage.video.business.output.OperationType;
import java.util.Stack;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OperationSaveHelper.kt */
@SourceDebugExtension({"SMAP\nOperationSaveHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OperationSaveHelper.kt\ncom/oplus/gallery/videoeditorpage/video/business/output/OperationSaveHelper\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,409:1\n46#2,3:410\n288#3,2:413\n*S KotlinDebug\n*F\n+ 1 OperationSaveHelper.kt\ncom/oplus/gallery/videoeditorpage/video/business/output/OperationSaveHelper\n*L\n329#1:410,3\n371#1:413,2\n*E\n"})
/* loaded from: classes11.dex */
public final class jge {

    /* renamed from: a  reason: collision with root package name */
    public final ch6 f5889a;
    public a b;
    public final lge c;
    public final Stack<sbj> d = new Stack<>();
    public final Stack<sbj> e = new Stack<>();
    public ITimeline f;

    /* compiled from: OperationSaveHelper.kt */
    /* loaded from: classes11.dex */
    public interface a {
    }

    public jge(Context context, ch6 ch6) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ch6, "editorEngine");
        this.f5889a = ch6;
        this.c = new lge(context);
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x005e A[EDGE_INSN: B:40:0x005e->B:26:0x005e ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String a(com.oplus.gallery.videoeditorpage.video.business.output.OperationType r9, java.lang.String r10, java.lang.String r11) {
        /*
            r0 = 1
            r1 = 0
            if (r11 == 0) goto L_0x000d
            int r2 = r11.length()
            if (r2 != 0) goto L_0x000b
            goto L_0x000d
        L_0x000b:
            r2 = r1
            goto L_0x000e
        L_0x000d:
            r2 = r0
        L_0x000e:
            if (r2 == 0) goto L_0x0011
            return r10
        L_0x0011:
            java.util.ArrayList<com.oplus.gallery.videoeditorpage.video.business.output.OperationType> r2 = com.oplus.aiunit.vision.lge.b
            boolean r9 = r2.contains(r9)
            r2 = 3
            java.lang.String r3 = "OperationSaveHelper"
            if (r9 == 0) goto L_0x007f
            com.oplus.gallery.videoeditorpage.resource.manager.filter.FilterManager r9 = com.oplus.gallery.videoeditorpage.resource.manager.filter.FilterManager.INSTANCE
            java.util.List r9 = r9.getFilterCaches()
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
        L_0x0028:
            boolean r4 = r9.hasNext()
            r5 = 0
            if (r4 == 0) goto L_0x005d
            java.lang.Object r4 = r9.next()
            r6 = r4
            com.oplus.gallery.videoeditorpage.resource.room.entity.FilterEntity r6 = (com.oplus.gallery.videoeditorpage.resource.room.entity.FilterEntity) r6
            java.lang.String r7 = r6.getFilePath()
            java.lang.String r8 = "getFilePath(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r8)
            int r7 = r7.length()
            if (r7 <= 0) goto L_0x0047
            r7 = r0
            goto L_0x0048
        L_0x0047:
            r7 = r1
        L_0x0048:
            if (r7 == 0) goto L_0x0059
            java.lang.String r6 = r6.getFilePath()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r8)
            boolean r6 = kotlin.text.StringsKt.e(r6, r11)
            if (r6 == 0) goto L_0x0059
            r6 = r0
            goto L_0x005a
        L_0x0059:
            r6 = r1
        L_0x005a:
            if (r6 == 0) goto L_0x0028
            goto L_0x005e
        L_0x005d:
            r4 = r5
        L_0x005e:
            com.oplus.gallery.videoeditorpage.resource.room.entity.FilterEntity r4 = (com.oplus.gallery.videoeditorpage.resource.room.entity.FilterEntity) r4
            if (r4 == 0) goto L_0x0066
            java.lang.String r5 = r4.getFilterName()
        L_0x0066:
            java.lang.String r9 = "[getReplaceString] filter name is "
            com.oplus.aiunit.vision.w8k.a(r9, r5, r3, r2)
            if (r5 == 0) goto L_0x0075
            int r9 = r5.length()
            if (r9 != 0) goto L_0x0074
            goto L_0x0075
        L_0x0074:
            r0 = r1
        L_0x0075:
            if (r0 == 0) goto L_0x0078
            return r10
        L_0x0078:
            java.lang.String r9 = "%s"
            java.lang.String r9 = kotlin.text.StringsKt.C(r10, r9, r5)
            return r9
        L_0x007f:
            java.lang.String r9 = "[getReplaceString] operateTip is "
            java.lang.String r9 = r9.concat(r10)
            com.oplus.aiunit.vision.kg8.b(r3, r2, r9)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jge.a(com.oplus.gallery.videoeditorpage.video.business.output.OperationType, java.lang.String, java.lang.String):java.lang.String");
    }

    public final String b(OperationType operationType) {
        String str;
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        lge lge = this.c;
        lge.getClass();
        Intrinsics.checkNotNullParameter(operationType, "type");
        Pair pair = (Pair) lge.f6757a.get(operationType);
        if (pair != null && (str = (String) pair.getFirst()) != null) {
            return str;
        }
        kg8.l("OperationTipsConfig", 3, " getUndoTips. operationType is illegal", null);
        return "";
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x007b  */
    @androidx.annotation.MainThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline c(boolean r10) {
        /*
            r9 = this;
            boolean r0 = com.oplus.aiunit.vision.w0m.c()
            r1 = 3
            java.lang.String r2 = "OperationSaveHelper"
            r3 = 0
            if (r0 != 0) goto L_0x0010
            java.lang.String r9 = "restoreUndoByTop not in main thread"
            com.oplus.aiunit.vision.kg8.l(r2, r1, r9, r3)
            return r3
        L_0x0010:
            java.lang.String r0 = "undo start"
            com.oplus.aiunit.vision.kg8.b(r2, r1, r0)
            java.util.Stack<com.oplus.aiunit.vision.sbj> r0 = r9.d
            int r4 = r0.size()
            if (r4 <= 0) goto L_0x0064
            java.lang.Object r5 = r0.peek()
            com.oplus.aiunit.vision.sbj r5 = (com.oplus.aiunit.vision.sbj) r5
            boolean r6 = r5 instanceof com.oplus.aiunit.vision.ddm
            java.lang.String r7 = "restoreUndoByTop, oldTimeline is null!"
            if (r6 == 0) goto L_0x0038
            com.oplus.aiunit.vision.ddm r5 = (com.oplus.aiunit.vision.ddm) r5
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline r4 = r5.c
            if (r4 != 0) goto L_0x0033
            com.oplus.aiunit.vision.kg8.l(r2, r1, r7, r3)
            return r3
        L_0x0033:
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline r4 = r4.clone()
            goto L_0x0073
        L_0x0038:
            r5 = -1
            int r4 = r4 + r5
        L_0x003a:
            if (r5 >= r4) goto L_0x0058
            java.lang.Object r6 = r0.get(r4)
            com.oplus.aiunit.vision.sbj r6 = (com.oplus.aiunit.vision.sbj) r6
            boolean r8 = r6 instanceof com.oplus.aiunit.vision.ddm
            if (r8 == 0) goto L_0x0055
            com.oplus.aiunit.vision.ddm r6 = (com.oplus.aiunit.vision.ddm) r6
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline r4 = r6.c
            if (r4 != 0) goto L_0x0050
            com.oplus.aiunit.vision.kg8.l(r2, r1, r7, r3)
            return r3
        L_0x0050:
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline r4 = r4.clone()
            goto L_0x0059
        L_0x0055:
            int r4 = r4 + -1
            goto L_0x003a
        L_0x0058:
            r4 = r3
        L_0x0059:
            if (r4 != 0) goto L_0x0073
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline r4 = r9.f
            if (r4 == 0) goto L_0x0072
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline r4 = r4.clone()
            goto L_0x0073
        L_0x0064:
            java.lang.String r4 = "stack size is 0, restore by basic timeline"
            com.oplus.aiunit.vision.kg8.b(r2, r1, r4)
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline r4 = r9.f
            if (r4 == 0) goto L_0x0072
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline r4 = r4.clone()
            goto L_0x0073
        L_0x0072:
            r4 = r3
        L_0x0073:
            if (r4 != 0) goto L_0x007b
            java.lang.String r9 = "restoreUndoByTop basicTimeline is null"
            com.oplus.aiunit.vision.kg8.l(r2, r1, r9, r3)
            return r3
        L_0x007b:
            com.oplus.aiunit.vision.ch6 r3 = r9.f5889a
            r3.W(r4, r10)
            com.oplus.aiunit.vision.jge$a r10 = r9.b
            if (r10 == 0) goto L_0x0093
            int r0 = r0.size()
            java.util.Stack<com.oplus.aiunit.vision.sbj> r9 = r9.e
            int r9 = r9.size()
            com.oplus.gallery.videoeditorpage.video.app.EditorActivity r10 = (com.oplus.gallery.videoeditorpage.video.app.EditorActivity) r10
            r10.o0(r0, r9)
        L_0x0093:
            java.lang.String r9 = "undo end"
            com.oplus.aiunit.vision.kg8.b(r2, r1, r9)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jge.c(boolean):com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline");
    }

    @MainThread
    public final void d(OperationType operationType, String str) {
        e(this.f5889a.t(), operationType, true, str);
    }

    @MainThread
    public final void e(ITimeline iTimeline, OperationType operationType, boolean z, String str) {
        ddm ddm;
        Unit unit;
        if (iTimeline == null) {
            kg8.l("OperationSaveHelper", 3, "[saveTimeline] timeline is null", null);
        } else if (!w0m.c()) {
            kg8.l("OperationSaveHelper", 3, "saveTimeline not in main thread", null);
        } else {
            Stack<sbj> stack = this.e;
            if (z) {
                while (!stack.isEmpty()) {
                    stack.pop();
                }
            }
            kg8.b("OperationSaveHelper", 3, "saveTimeline");
            Stack<sbj> stack2 = this.d;
            stack2.push(new ddm(iTimeline.clone(), operationType, str));
            if (stack2.size() > 50) {
                sbj remove = stack2.remove(0);
                if (remove instanceof ddm) {
                    ddm = (ddm) remove;
                } else {
                    ddm = null;
                }
                if (ddm != null) {
                    this.f = ddm.c;
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    kg8.l("OperationSaveHelper", 3, "saveTimeline SaveInfo type error!", null);
                    return;
                }
            }
            a aVar = this.b;
            if (aVar != null) {
                ((EditorActivity) aVar).o0(stack2.size(), stack.size());
            }
            kg8.b("OperationSaveHelper", 3, "saveTimeline end");
            this.f5889a.getClass();
        }
    }
}
