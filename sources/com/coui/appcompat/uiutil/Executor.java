package com.coui.appcompat.uiutil;

import com.coui.appcompat.uiutil.Domain;
import com.coui.appcompat.uiutil.Rule;

/* loaded from: classes5.dex */
public interface Executor<T extends Rule<? extends Domain>, U extends Domain> {
    Executor<T, U> execute(T t, U u);
}
