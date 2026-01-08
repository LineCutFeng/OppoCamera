package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.channel.client.utils.ClientDI;
import kotlin.Lazy;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes7.dex */
public abstract class nao {
    private final Lazy context$delegate;

    /* loaded from: classes7.dex */
    public static final class a implements Lazy<Context> {
        @Override // kotlin.Lazy
        public final Context getValue() {
            return null;
        }

        @Override // kotlin.Lazy
        public final boolean isInitialized() {
            return false;
        }
    }

    public nao() {
        Lazy<?> lazy;
        ClientDI clientDI = ClientDI.INSTANCE;
        if (clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(Context.class)) == null) {
            clientDI.onError("the class of [" + ((Object) Reflection.getOrCreateKotlinClass(Context.class).getSimpleName()) + "] are not injected");
            lazy = new a();
        } else {
            Lazy<?> lazy2 = clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(Context.class));
            if (lazy2 != null) {
                lazy = lazy2;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Lazy<T of com.oplus.channel.client.utils.ClientDI.injectSingle>");
            }
        }
        this.context$delegate = lazy;
    }

    public abstract byte[] get(String str);

    public final Context getContext() {
        return (Context) this.context$delegate.getValue();
    }

    public abstract void update(String str, byte[] bArr);
}
