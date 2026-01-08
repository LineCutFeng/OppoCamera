package com.oplus.aiunit.aikit.base.plugin.utils.pipelining;

/* loaded from: classes6.dex */
public interface Node {

    /* loaded from: classes6.dex */
    public static final class DefaultImpls {
        public static int getPriority(Node node) {
            return 0;
        }

        public static long getTimeout(Node node) {
            return 600000;
        }
    }

    String getNameId();

    int getPriority();

    String getTargetPoolId();

    long getTimeout();

    void run(NodeContext nodeContext);
}
