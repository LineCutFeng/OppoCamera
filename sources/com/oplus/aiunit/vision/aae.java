package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.aisubsystem.sdk.common.tasks.Task;
import com.oplus.aisubsystem.sdk.common.tasks.impl.OnFailurePendingResult;
import com.oplus.aiunit.vision.rf5;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector.FilterSelector;
import com.oplus.tbl.exoplayer2.audio.AudioRendererEventListener;
import com.oplus.tbl.exoplayer2.decoder.DecoderCounters;
import com.oplus.tbl.exoplayer2.effect.MultipleInputVideoGraph;
import com.oplus.tbl.exoplayer2.video.VideoRendererEventListener;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class aae implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1839a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ aae(int i, Object obj, Object obj2) {
        this.f1839a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f1839a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                OnFailurePendingResult.a((OnFailurePendingResult) obj2, (Task) obj);
                return;
            case 1:
                rf5.a aVar = (rf5.a) obj2;
                String format = String.format("%s :%s", sf5.a(4, rf5.this.f9442a), (String) obj);
                if (aVar.b != -1) {
                    ArrayList<String> arrayList = aVar.f9443a;
                    if (!arrayList.contains(format)) {
                        arrayList.add(aVar.b, format);
                    }
                }
                aVar.b();
                aVar.notifyDataSetChanged();
                return;
            case 2:
                EditorLinearListView editorLinearListView = (EditorLinearListView) obj2;
                FilterSelector filterSelector = (FilterSelector) obj;
                COUIMoveEaseInterpolator cOUIMoveEaseInterpolator = FilterSelector.t;
                Intrinsics.checkNotNullParameter(editorLinearListView, "$listView");
                Intrinsics.checkNotNullParameter(filterSelector, "this$0");
                editorLinearListView.scrollToPosition(filterSelector.j);
                filterSelector.s.onScrolled(editorLinearListView, 0, 0);
                return;
            case 3:
                ((AudioRendererEventListener.EventDispatcher) obj2).lambda$enabled$0((DecoderCounters) obj);
                return;
            case 4:
                ((MultipleInputVideoGraph) obj2).lambda$handleVideoFrameProcessingException$2((Exception) obj);
                return;
            default:
                ((VideoRendererEventListener.EventDispatcher) obj2).lambda$videoCodecError$9((Exception) obj);
                return;
        }
    }
}
