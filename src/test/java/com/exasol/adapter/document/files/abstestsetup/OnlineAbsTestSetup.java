package com.exasol.adapter.document.files.abstestsetup;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

import com.azure.storage.blob.BlobServiceClient;
import com.azure.storage.blob.BlobServiceClientBuilder;

public class OnlineAbsTestSetup implements AbsTestSetup {
    private static final String KEY_FILE = "abs-cs.json";
    private final String connectionString;
    private final BlobServiceClient blobServiceClient;

    public OnlineAbsTestSetup() {
        this(Path.of(KEY_FILE));
    }

    OnlineAbsTestSetup(final Path keyFile) {
        if (!Files.exists(keyFile)) {
            throw new IllegalStateException("Could not find " + KEY_FILE
                    + ". Please create a azure blob storage account, get the connection string and store it in this project as "
                    + KEY_FILE + ".");
        }
        try {
            this.connectionString = Files.readString(keyFile).strip();
            if (this.connectionString.isEmpty()) {
                throw new IllegalStateException("Azure connection string in " + keyFile + " is empty.");
            }
            try {
                this.blobServiceClient = new BlobServiceClientBuilder().connectionString(this.connectionString)
                        .buildClient();
            } catch (final IllegalArgumentException exception) {
                throw new IllegalStateException("Azure connection string in " + keyFile + " is invalid.");
            }
        } catch (final IOException exception) {
            throw new UncheckedIOException("Failed to read abs credentials from file.", exception);
        }
    }

    @Override
    public BlobServiceClient getAbsClient() {
        return this.blobServiceClient;
    }

    @Override
    public void close() {
        // nothing to do
    }

    @Override
    public boolean useSsl() {
        return true;
    }

    @Override
    public Optional<InetSocketAddress> getInetSocketAddress() {
        return Optional.empty();
    }

    @Override
    public String getConnectionString(final InetSocketAddress inetSocketAddress) {
        return this.connectionString;
    }
}
