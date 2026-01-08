package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.SparseArray;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.GridLayoutManager;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.aiask.data.QueryScope;
import com.oplus.dmp.sdk.aiask.data.Reference;
import com.oplus.support.dmp.aiask.R$integer;
import com.oplus.support.dmp.aiask.adapter.PanelResultAdapter;
import com.oplus.support.dmp.aiask.viewmodel.AIAskViewModel;
import com.oplus.support.dmp.aiask.widget.DividerItemDecoration;
import com.oplus.support.dmp.aiask.widget.DrawBackgroundItemDecoration;
import com.oplus.support.dmp.aiask.widget.VerticalSpaceItemDecoration;
import com.support.appcompat.R$attr;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* compiled from: AIAskResultPanel.kt */
@DebugMetadata(c = "com.oplus.support.dmp.aiask.panel.AIAskResultPanel$showAIAskResultSheetDialog$1$3", f = "AIAskResultPanel.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class o0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ AIAskViewModel $mViewModel;
    int label;
    final /* synthetic */ p0 this$0;

    /* compiled from: AIAskResultPanel.kt */
    /* loaded from: classes8.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ AIAskViewModel f7853a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ p0 c;

        public a(AIAskViewModel aIAskViewModel, Context context, p0 p0Var) {
            this.f7853a = aIAskViewModel;
            this.b = context;
            this.c = p0Var;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            boolean z;
            boolean z2;
            PanelResultAdapter panelResultAdapter;
            boolean z3;
            boolean z4;
            ow owVar = (ow) obj;
            if (owVar.k) {
                CopyOnWriteArrayList<Reference> copyOnWriteArrayList = owVar.l;
                AIAskViewModel aIAskViewModel = this.f7853a;
                QueryScope[] d = aIAskViewModel.f16049a.d();
                LinkedHashMap linkedHashMap = wr4.f11820a;
                Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "<this>");
                Intrinsics.checkNotNullParameter(d, AIAskManager.KEY_AI_SEARCH_PREFER_SCOPE);
                SparseArray<Map<String, List<Reference>>> sparseArray = new SparseArray<>();
                int length = d.length;
                boolean z5 = false;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        sparseArray.put(0, MapsKt.emptyMap());
                        sparseArray.put(1, wr4.e(copyOnWriteArrayList));
                        break;
                    }
                    QueryScope queryScope = d[i];
                    ArrayList arrayList = new ArrayList();
                    for (T t : copyOnWriteArrayList) {
                        if (((Reference) t).getDataType() == queryScope) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            arrayList.add(t);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        sparseArray.put(0, wr4.e(arrayList));
                        ArrayList arrayList2 = new ArrayList();
                        for (T t2 : copyOnWriteArrayList) {
                            if (((Reference) t2).getDataType() != queryScope) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                arrayList2.add(t2);
                            }
                        }
                        sparseArray.put(1, wr4.e(arrayList2));
                    } else {
                        i++;
                    }
                }
                Context context = this.b;
                int integer = context.getResources().getInteger(R$integer.ai_ask_picture_panel_column);
                p0 p0Var = this.c;
                COUIBottomSheetDialog cOUIBottomSheetDialog = p0Var.f8291a;
                if (cOUIBottomSheetDialog == null || !cOUIBottomSheetDialog.isShowing()) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z || (panelResultAdapter = p0Var.b) == null) {
                    if (aIAskViewModel.f16049a.d().length == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    PanelResultAdapter panelResultAdapter2 = new PanelResultAdapter(aIAskViewModel, sparseArray, !z2);
                    p0Var.b = panelResultAdapter2;
                    panelResultAdapter2.l = true;
                    panelResultAdapter2.M(panelResultAdapter2.g, panelResultAdapter2.h);
                    COUIRecyclerView cOUIRecyclerView = p0Var.c;
                    if (cOUIRecyclerView != null) {
                        cOUIRecyclerView.setItemAnimator(null);
                        cOUIRecyclerView.setLayoutManager(new GridLayoutManager(context, integer, 1, false));
                        cOUIRecyclerView.setItemViewCacheSize(15);
                        DrawBackgroundItemDecoration drawBackgroundItemDecoration = new DrawBackgroundItemDecoration(COUIContextUtil.getAttrColor(context, R$attr.couiColorCard));
                        List listOf = CollectionsKt.listOf((Object[]) new Integer[]{Boxing.boxInt(4), Boxing.boxInt(6), Boxing.boxInt(7), Boxing.boxInt(5), Boxing.boxInt(8), Boxing.boxInt(3)});
                        Intrinsics.checkNotNullParameter(listOf, "itemType");
                        drawBackgroundItemDecoration.f.addAll(listOf);
                        cOUIRecyclerView.addItemDecoration(drawBackgroundItemDecoration);
                        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(context, wr4.b(32.0f), wr4.b(32.0f));
                        List listOf2 = CollectionsKt.listOf((Object[]) new Integer[]{Boxing.boxInt(4), Boxing.boxInt(6), Boxing.boxInt(5), Boxing.boxInt(8), Boxing.boxInt(3)});
                        Intrinsics.checkNotNullParameter(listOf2, "itemType");
                        dividerItemDecoration.d.addAll(listOf2);
                        cOUIRecyclerView.addItemDecoration(dividerItemDecoration);
                        cOUIRecyclerView.setAdapter(p0Var.b);
                        if (cOUIRecyclerView.getItemDecorationCount() == 0) {
                            cOUIRecyclerView.addItemDecoration(new VerticalSpaceItemDecoration(wr4.c(16)));
                        }
                    }
                } else {
                    if (aIAskViewModel.f16049a.d().length == 0) {
                        z5 = true;
                    }
                    panelResultAdapter.M(sparseArray, !z5);
                    return Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o0(AIAskViewModel aIAskViewModel, Context context, p0 p0Var, Continuation<? super o0> continuation) {
        super(2, continuation);
        this.$mViewModel = aIAskViewModel;
        this.$context = context;
        this.this$0 = p0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new o0(this.$mViewModel, this.$context, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AIAskViewModel aIAskViewModel = this.$mViewModel;
            MutableSharedFlow<ow> mutableSharedFlow = aIAskViewModel.b;
            a aVar = new a(aIAskViewModel, this.$context, this.this$0);
            this.label = 1;
            if (mutableSharedFlow.collect(aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((o0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
