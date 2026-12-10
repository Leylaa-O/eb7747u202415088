package com.coldchain.storage.platform.u202415088.storage.application.commandservices;

import com.coldchain.storage.platform.u202415088.shared.application.result.ApplicationError;
import com.coldchain.storage.platform.u202415088.shared.application.result.Result;
import com.coldchain.storage.platform.u202415088.storage.application.commands.CreateColdRoomCommand;

public interface ColdRoomCommandService {
    Result<Long, ApplicationError> handle(CreateColdRoomCommand command);
}
