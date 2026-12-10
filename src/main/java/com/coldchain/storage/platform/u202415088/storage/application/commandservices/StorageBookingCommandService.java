package com.coldchain.storage.platform.u202415088.storage.application.commandservices;

import com.coldchain.storage.platform.u202415088.shared.application.result.ApplicationError;
import com.coldchain.storage.platform.u202415088.shared.application.result.Result;
import com.coldchain.storage.platform.u202415088.storage.application.commands.CreateStorageBookingCommand;

public interface StorageBookingCommandService {
    Result<Long, ApplicationError> handle(CreateStorageBookingCommand command);
}

