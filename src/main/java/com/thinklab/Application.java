package com.thinklab;

import com.thinklab.kit.startup.ServiceLauncher;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

import java.security.Security;

/** Starts the service the way every service of the platform starts (kit ADR-013). */
public class Application {

    public static void main(String[] args) {
        // This service hashes with algorithms the JDK does not have.
        Security.addProvider(new BouncyCastleProvider());
        ServiceLauncher.run(Application.class, args);
    }
}
