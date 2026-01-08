package com.oplus.aiunit.vision;

import com.oplus.gallery.olive_editor.OLiveEditor;
import com.oplus.gallery.photoeditor.editingvvm.output.task.SaveTaskException;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CreateOliveTask.kt */
@SourceDebugExtension({"SMAP\nCreateOliveTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreateOliveTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/olive/CreateOliveTaskKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,276:1\n1855#2,2:277\n*S KotlinDebug\n*F\n+ 1 CreateOliveTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/olive/CreateOliveTaskKt\n*L\n256#1:277,2\n*E\n"})
/* loaded from: classes10.dex */
public final class ay4 {

    /* compiled from: CreateOliveTask.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ List<String> $effectKeys;
        final /* synthetic */ Ref.ObjectRef<Integer> $oliveEditorFlag;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.ObjectRef<Integer> objectRef, List<String> list) {
            super(0);
            this.$oliveEditorFlag = objectRef;
            this.$effectKeys = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateOliveEditorFlag], flag=" + this.$oliveEditorFlag.element + ", keys=" + this.$effectKeys;
        }
    }

    /* compiled from: CreateOliveTask.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateOliveEditorFlag], new editor flag is null";
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r5v15, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r5v17, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Integer a(List<String> list, npd npd, OLiveEditor oLiveEditor) {
        T t;
        Unit unit;
        Intrinsics.checkNotNullParameter(oLiveEditor, "oLiveEditor");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Unit unit2 = null;
        if (npd != null) {
            t = npd.e;
        } else {
            t = 0;
        }
        objectRef.element = t;
        if (list != null) {
            for (String str : list) {
                switch (str.hashCode()) {
                    case -2076080131:
                        if (!str.equals("TransformEffect")) {
                            break;
                        } else {
                            b(objectRef, 1);
                            break;
                        }
                    case 184076053:
                        if (!str.equals("WaterMarkEffect")) {
                            break;
                        } else {
                            b(objectRef, 8);
                            break;
                        }
                    case 623249952:
                        if (!str.equals("AdjustEffect")) {
                            break;
                        } else {
                            b(objectRef, 2);
                            break;
                        }
                    case 1883720521:
                        if (!str.equals("FilterEffect")) {
                            break;
                        } else {
                            b(objectRef, 4);
                            break;
                        }
                }
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            return (Integer) objectRef.element;
        }
        kg8.c("CreateOliveTask", 3, new a(objectRef, list));
        Integer num = (Integer) objectRef.element;
        if (num != null) {
            if (oLiveEditor.setOLiveEditorFlag(num.intValue())) {
                unit2 = Unit.INSTANCE;
            } else {
                throw new SaveTaskException(3, "update olive editor flag failed");
            }
        }
        if (unit2 == null) {
            kg8.c("CreateOliveTask", 3, b.INSTANCE);
        }
        return (Integer) objectRef.element;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.Integer] */
    public static final void b(Ref.ObjectRef<Integer> objectRef, int i) {
        Integer num = objectRef.element;
        if (num != null) {
            i |= num.intValue();
        }
        objectRef.element = Integer.valueOf(i);
    }
}
