package com.oplus.dmp.sdk.aiask;

import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CommonStateHandler.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0016\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB3\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0001H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0001X\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/CommonStateHandler;", "Lcom/oplus/dmp/sdk/aiask/ErrorCodeHandler;", "errorCodeMap", "", "", "handle", "Lkotlin/Function1;", "", "next", "(Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lcom/oplus/dmp/sdk/aiask/ErrorCodeHandler;)V", "handleErrorCode", "", "errorCode", "setNext", "Companion", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public class CommonStateHandler implements ErrorCodeHandler {
    public static final Companion Companion = new Companion(null);
    private final Set<Integer> errorCodeMap;
    private final Function1<Integer, Unit> handle;
    private ErrorCodeHandler next;

    /* compiled from: CommonStateHandler.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0006\"\u00020\u0004¢\u0006\u0002\u0010\u0007J\u0012\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/CommonStateHandler$Companion;", "", "()V", "makeHandlerChain", "Lcom/oplus/dmp/sdk/aiask/ErrorCodeHandler;", "handler", "", "([Lcom/oplus/dmp/sdk/aiask/ErrorCodeHandler;)Lcom/oplus/dmp/sdk/aiask/ErrorCodeHandler;", "then", "next", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ErrorCodeHandler makeHandlerChain(ErrorCodeHandler... errorCodeHandlerArr) {
            Intrinsics.checkNotNullParameter(errorCodeHandlerArr, "handler");
            ErrorCodeHandler errorCodeHandler = errorCodeHandlerArr[0];
            int length = errorCodeHandlerArr.length;
            ErrorCodeHandler errorCodeHandler2 = errorCodeHandler;
            for (int i = 1; i < length; i++) {
                errorCodeHandler2 = then(errorCodeHandler2, errorCodeHandlerArr[i]);
            }
            return errorCodeHandler;
        }

        public final ErrorCodeHandler then(ErrorCodeHandler errorCodeHandler, ErrorCodeHandler errorCodeHandler2) {
            Intrinsics.checkNotNullParameter(errorCodeHandler, "<this>");
            Intrinsics.checkNotNullParameter(errorCodeHandler2, "next");
            return errorCodeHandler.setNext(errorCodeHandler2);
        }

        private Companion() {
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public CommonStateHandler(Set<Integer> set, Function1<? super Integer, Unit> function1, ErrorCodeHandler errorCodeHandler) {
        Intrinsics.checkNotNullParameter(set, "errorCodeMap");
        Intrinsics.checkNotNullParameter(function1, "handle");
        this.errorCodeMap = set;
        this.handle = function1;
        this.next = errorCodeHandler;
    }

    @Override // com.oplus.dmp.sdk.aiask.ErrorCodeHandler
    public boolean handleErrorCode(int i) {
        if (this.errorCodeMap.contains(Integer.valueOf(i))) {
            this.handle.invoke(Integer.valueOf(i));
            return true;
        }
        ErrorCodeHandler errorCodeHandler = this.next;
        if (errorCodeHandler != null) {
            return errorCodeHandler.handleErrorCode(i);
        }
        return false;
    }

    @Override // com.oplus.dmp.sdk.aiask.ErrorCodeHandler
    public ErrorCodeHandler setNext(ErrorCodeHandler errorCodeHandler) {
        Intrinsics.checkNotNullParameter(errorCodeHandler, "next");
        this.next = errorCodeHandler;
        Intrinsics.checkNotNull(errorCodeHandler);
        return errorCodeHandler;
    }

    public /* synthetic */ CommonStateHandler(Set set, Function1 function1, ErrorCodeHandler errorCodeHandler, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(set, function1, (i & 4) != 0 ? null : errorCodeHandler);
    }
}
