package io.elsci.intellijchemplugin.action;

import com.intellij.notification.Notification;
import com.intellij.notification.NotificationType;
import com.intellij.notification.Notifications;
import com.intellij.openapi.vfs.VirtualFileEvent;
import com.intellij.openapi.vfs.VirtualFileListener;
import com.intellij.openapi.vfs.newvfs.BulkFileListener;
import com.intellij.openapi.vfs.newvfs.events.VFileContentChangeEvent;
import com.intellij.openapi.vfs.newvfs.events.VFileEvent;
import io.elsci.intellijchemplugin.ui.MoleculePreviewFileEditor;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class MoleculeFileListener implements BulkFileListener {

    private final MoleculePreviewFileEditor preview;

    public MoleculeFileListener(MoleculePreviewFileEditor preview) {
        this.preview = preview;
    }

    @Override
    public void after(@NotNull List<? extends VFileEvent> events) {
        for (VFileEvent event : events) {
            if (event instanceof VFileContentChangeEvent
                    && event.getFile().equals(preview.getFile())) {
                preview.updatePreview();
            }
        }
    }
}