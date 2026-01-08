package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.collection.ArrayMap;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.oplus.gallery.videoeditorpage.video.business.music.EditorSongUIController;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditorSongState.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.music.EditorSongState$validateImageClips$1$1", f = "EditorSongState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nEditorSongState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorSongState.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/EditorSongState$validateImageClips$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,587:1\n766#2:588\n857#2,2:589\n1855#2,2:591\n187#3,3:593\n*S KotlinDebug\n*F\n+ 1 EditorSongState.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/EditorSongState$validateImageClips$1$1\n*L\n499#1:588\n499#1:589,2\n503#1:591,2\n509#1:593,3\n*E\n"})
/* loaded from: classes11.dex */
public final class cr6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LifecycleCoroutineScope $lifecycleScope;
    int label;
    final /* synthetic */ com.oplus.gallery.videoeditorpage.video.business.music.a this$0;

    /* compiled from: EditorSongState.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.music.EditorSongState$validateImageClips$1$1$3$1", f = "EditorSongState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes11.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ com.oplus.gallery.videoeditorpage.video.business.music.a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.oplus.gallery.videoeditorpage.video.business.music.a aVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                com.oplus.gallery.videoeditorpage.video.business.music.a aVar = this.this$0;
                int i = com.oplus.gallery.videoeditorpage.video.business.music.a.D;
                EditorSongUIController editorSongUIController = (EditorSongUIController) aVar.f3646a;
                if (editorSongUIController != null) {
                    editorSongUIController.B0();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cr6(com.oplus.gallery.videoeditorpage.video.business.music.a aVar, LifecycleCoroutineScope lifecycleCoroutineScope, Continuation<? super cr6> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$lifecycleScope = lifecycleCoroutineScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new cr6(this.this$0, this.$lifecycleScope, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ArrayList<d6a> arrayList;
        String str;
        boolean z;
        boolean z2;
        List<d6a> e3;
        ipa ipa;
        boolean z3;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            com.oplus.gallery.videoeditorpage.video.business.music.a aVar = this.this$0;
            int i = com.oplus.gallery.videoeditorpage.video.business.music.a.D;
            spa O0 = aVar.O0();
            if (O0 == null || (e3 = O0.e3()) == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                for (Object obj2 : e3) {
                    d6a d6a = (d6a) obj2;
                    if (d6a instanceof ipa) {
                        ipa = (ipa) d6a;
                    } else {
                        ipa = null;
                    }
                    if (ipa == null || ipa.a() != 1) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        arrayList.add(obj2);
                    }
                }
            }
            if (arrayList != null) {
                com.oplus.gallery.videoeditorpage.video.business.music.a aVar2 = this.this$0;
                for (d6a d6a2 : arrayList) {
                    String filePath = d6a2.getFilePath();
                    Intrinsics.checkNotNull(filePath);
                    if (xpc.c(filePath)) {
                        str = xpc.a(filePath);
                    } else {
                        str = filePath;
                    }
                    qlc g = fwb.g(Uri.parse(str));
                    ArrayMap arrayMap = (ArrayMap) aVar2.z.getValue();
                    if (g != null) {
                        z = vlc.r(g);
                    } else {
                        z = false;
                    }
                    if (z || xpc.c(filePath)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    arrayMap.put(filePath, Boxing.boxBoolean(z2));
                }
            }
            ArrayMap arrayMap2 = (ArrayMap) this.this$0.z.getValue();
            if (!arrayMap2.isEmpty()) {
                Iterator it = arrayMap2.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    kg8.b("EditorSongState", 3, "[validateImageClips] key=" + ((String) entry.getKey()) + ", value=" + entry.getValue() + '}');
                    if (Intrinsics.areEqual(entry.getValue(), Boxing.boxBoolean(true))) {
                        break;
                    }
                }
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(this.$lifecycleScope, tfj.i(Dispatchers.INSTANCE), null, new a(this.this$0, null), 2, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((cr6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
