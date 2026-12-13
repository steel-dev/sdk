# Steel

Types:

- <code><a href="./src/resources/top-level.ts">PdfResponse</a></code>
- <code><a href="./src/resources/top-level.ts">ScrapeResponse</a></code>
- <code><a href="./src/resources/top-level.ts">ScreenshotResponse</a></code>

Methods:

- <code title="post /v1/pdf">client.<a href="./src/index.ts">pdf</a>({ ...params }) -> PdfResponse</code>
- <code title="post /v1/scrape">client.<a href="./src/index.ts">scrape</a>({ ...params }) -> ScrapeResponse</code>
- <code title="post /v1/screenshot">client.<a href="./src/index.ts">screenshot</a>({ ...params }) -> ScreenshotResponse</code>

# APIKeys

Types:

- <code><a href="./src/resources/api-keys.ts">APIKey</a></code>

Methods:

- <code title="post /v1/api-keys">client.apiKeys.<a href="./src/resources/api-keys.ts">create</a>({ ...params }) -> APIKey</code>

# Credentials

Types:

- <code><a href="./src/resources/credentials.ts">CredentialCreateResponse</a></code>
- <code><a href="./src/resources/credentials.ts">CredentialUpdateResponse</a></code>
- <code><a href="./src/resources/credentials.ts">CredentialListResponse</a></code>
- <code><a href="./src/resources/credentials.ts">CredentialDeleteResponse</a></code>

Methods:

- <code title="post /v1/credentials">client.credentials.<a href="./src/resources/credentials.ts">create</a>({ ...params }) -> CredentialCreateResponse</code>
- <code title="put /v1/credentials">client.credentials.<a href="./src/resources/credentials.ts">update</a>({ ...params }) -> CredentialUpdateResponse</code>
- <code title="get /v1/credentials">client.credentials.<a href="./src/resources/credentials.ts">list</a>({ ...params }) -> CredentialListResponse</code>
- <code title="delete /v1/credentials">client.credentials.<a href="./src/resources/credentials.ts">delete</a>({ ...params }) -> CredentialDeleteResponse</code>

# Extensions

Types:

- <code><a href="./src/resources/extensions.ts">ExtensionUpdateResponse</a></code>
- <code><a href="./src/resources/extensions.ts">ExtensionListResponse</a></code>
- <code><a href="./src/resources/extensions.ts">ExtensionDeleteResponse</a></code>
- <code><a href="./src/resources/extensions.ts">ExtensionDeleteAllResponse</a></code>
- <code><a href="./src/resources/extensions.ts">ExtensionUploadResponse</a></code>

Methods:

- <code title="put /v1/extensions/{extensionId}">client.extensions.<a href="./src/resources/extensions.ts">update</a>(extensionId, { ...params }) -> ExtensionUpdateResponse</code>
- <code title="get /v1/extensions">client.extensions.<a href="./src/resources/extensions.ts">list</a>() -> ExtensionListResponse</code>
- <code title="delete /v1/extensions/{extensionId}">client.extensions.<a href="./src/resources/extensions.ts">delete</a>(extensionId) -> ExtensionDeleteResponse</code>
- <code title="delete /v1/extensions">client.extensions.<a href="./src/resources/extensions.ts">deleteAll</a>() -> ExtensionDeleteAllResponse</code>
- <code title="get /v1/extensions/{extensionId}">client.extensions.<a href="./src/resources/extensions.ts">download</a>(extensionId) -> Response</code>
- <code title="post /v1/extensions">client.extensions.<a href="./src/resources/extensions.ts">upload</a>({ ...params }) -> ExtensionUploadResponse</code>

# Files

Types:

- <code><a href="./src/resources/files.ts">File</a></code>
- <code><a href="./src/resources/files.ts">Fileslist</a></code>

Methods:

- <code title="get /v1/files">client.files.<a href="./src/resources/files.ts">list</a>() -> Fileslist</code>
- <code title="delete /v1/files/{path}">client.files.<a href="./src/resources/files.ts">delete</a>(path\_) -> void</code>
- <code title="get /v1/files/{path}">client.files.<a href="./src/resources/files.ts">download</a>(path\_) -> Response</code>
- <code title="post /v1/files">client.files.<a href="./src/resources/files.ts">upload</a>({ ...params }) -> File</code>

# Profiles

Types:

- <code><a href="./src/resources/profiles.ts">ProfileCreateResponse</a></code>
- <code><a href="./src/resources/profiles.ts">ProfileUpdateResponse</a></code>
- <code><a href="./src/resources/profiles.ts">ProfileListResponse</a></code>
- <code><a href="./src/resources/profiles.ts">ProfileDeleteResponse</a></code>
- <code><a href="./src/resources/profiles.ts">ProfileGetResponse</a></code>

Methods:

- <code title="post /v1/profiles">client.profiles.<a href="./src/resources/profiles.ts">create</a>({ ...params }) -> ProfileCreateResponse</code>
- <code title="patch /v1/profiles/{id}">client.profiles.<a href="./src/resources/profiles.ts">update</a>(id, { ...params }) -> ProfileUpdateResponse</code>
- <code title="get /v1/profiles">client.profiles.<a href="./src/resources/profiles.ts">list</a>({ ...params }) -> ProfileListResponse</code>
- <code title="delete /v1/profiles/{id}">client.profiles.<a href="./src/resources/profiles.ts">delete</a>(id, { ...params }) -> ProfileDeleteResponse</code>
- <code title="get /v1/profiles/{id}">client.profiles.<a href="./src/resources/profiles.ts">get</a>(id, { ...params }) -> ProfileGetResponse</code>

# Projects

Types:

- <code><a href="./src/resources/projects.ts">Project</a></code>
- <code><a href="./src/resources/projects.ts">ProjectsList</a></code>

Methods:

- <code title="get /v1/projects/{id}">client.projects.<a href="./src/resources/projects.ts">retrieve</a>(id) -> Project</code>
- <code title="get /v1/projects">client.projects.<a href="./src/resources/projects.ts">list</a>() -> ProjectsList</code>

# SecretConnections

Types:

- <code><a href="./src/resources/secret-connections.ts">SecretConnectionCreateResponse</a></code>
- <code><a href="./src/resources/secret-connections.ts">SecretConnectionRetrieveResponse</a></code>
- <code><a href="./src/resources/secret-connections.ts">SecretConnectionUpdateResponse</a></code>
- <code><a href="./src/resources/secret-connections.ts">SecretConnectionListResponse</a></code>

Methods:

- <code title="post /v1/secret-connections">client.secretConnections.<a href="./src/resources/secret-connections.ts">create</a>({ ...params }) -> SecretConnectionCreateResponse</code>
- <code title="get /v1/secret-connections/{id}">client.secretConnections.<a href="./src/resources/secret-connections.ts">retrieve</a>(id, { ...params }) -> SecretConnectionRetrieveResponse</code>
- <code title="patch /v1/secret-connections/{id}">client.secretConnections.<a href="./src/resources/secret-connections.ts">update</a>(id, { ...params }) -> SecretConnectionUpdateResponse</code>
- <code title="get /v1/secret-connections">client.secretConnections.<a href="./src/resources/secret-connections.ts">list</a>({ ...params }) -> SecretConnectionListResponse</code>
- <code title="delete /v1/secret-connections/{id}">client.secretConnections.<a href="./src/resources/secret-connections.ts">delete</a>(id, { ...params }) -> void</code>
- <code title="post /v1/secret-connections/{id}/test">client.secretConnections.<a href="./src/resources/secret-connections.ts">test</a>(id, { ...params }) -> void</code>

# Sessions

Types:

- <code><a href="./src/resources/sessions/sessions.ts">Command</a></code>
- <code><a href="./src/resources/sessions/sessions.ts">CommandDialog</a></code>
- <code><a href="./src/resources/sessions/sessions.ts">CommandErrorInfo</a></code>
- <code><a href="./src/resources/sessions/sessions.ts">CommandExpectation</a></code>
- <code><a href="./src/resources/sessions/sessions.ts">CommandFrame</a></code>
- <code><a href="./src/resources/sessions/sessions.ts">CommandHeld</a></code>
- <code><a href="./src/resources/sessions/sessions.ts">CommandLocator</a></code>
- <code><a href="./src/resources/sessions/sessions.ts">CommandResult</a></code>
- <code><a href="./src/resources/sessions/sessions.ts">CommandTarget</a></code>
- <code><a href="./src/resources/sessions/sessions.ts">Session</a></code>
- <code><a href="./src/resources/sessions/sessions.ts">SessionContext</a></code>
- <code><a href="./src/resources/sessions/sessions.ts">SessionCredentials</a></code>
- <code><a href="./src/resources/sessions/sessions.ts">Sessionslist</a></code>
- <code><a href="./src/resources/sessions/sessions.ts">SessionAgentTracesResponse</a></code>
- <code><a href="./src/resources/sessions/sessions.ts">SessionCommandsResponse</a></code>
- <code><a href="./src/resources/sessions/sessions.ts">SessionComputerResponse</a></code>
- <code><a href="./src/resources/sessions/sessions.ts">SessionCostResponse</a></code>
- <code><a href="./src/resources/sessions/sessions.ts">SessionEventsResponse</a></code>
- <code><a href="./src/resources/sessions/sessions.ts">SessionLiveDetailsResponse</a></code>
- <code><a href="./src/resources/sessions/sessions.ts">SessionLiveStreamResponse</a></code>
- <code><a href="./src/resources/sessions/sessions.ts">SessionLogsResponse</a></code>
- <code><a href="./src/resources/sessions/sessions.ts">SessionReleaseResponse</a></code>
- <code><a href="./src/resources/sessions/sessions.ts">SessionReleaseAllResponse</a></code>
- <code><a href="./src/resources/sessions/sessions.ts">SessionReplaceMetadataResponse</a></code>
- <code><a href="./src/resources/sessions/sessions.ts">SessionSignalCatalogResponse</a></code>
- <code><a href="./src/resources/sessions/sessions.ts">SessionUpdateMetadataResponse</a></code>

Methods:

- <code title="post /v1/sessions">client.sessions.<a href="./src/resources/sessions/sessions.ts">create</a>({ ...params }) -> Session</code>
- <code title="get /v1/sessions/{id}">client.sessions.<a href="./src/resources/sessions/sessions.ts">retrieve</a>(id) -> Session</code>
- <code title="get /v1/sessions">client.sessions.<a href="./src/resources/sessions/sessions.ts">list</a>({ ...params }) -> SessionslistSessionsSessionsCursor</code>
- <code title="get /v1/sessions/{id}/agent-traces">client.sessions.<a href="./src/resources/sessions/sessions.ts">agentTraces</a>(id, { ...params }) -> SessionAgentTracesResponse</code>
- <code title="post /v1/sessions/{sessionId}/commands">client.sessions.<a href="./src/resources/sessions/sessions.ts">commands</a>(sessionId, { ...params }) -> SessionCommandsResponse</code>
- <code title="post /v1/sessions/{sessionId}/computer">client.sessions.<a href="./src/resources/sessions/sessions.ts">computer</a>(sessionId, { ...params }) -> SessionComputerResponse</code>
- <code title="get /v1/sessions/{id}/context">client.sessions.<a href="./src/resources/sessions/sessions.ts">context</a>(id) -> SessionContext</code>
- <code title="get /v1/sessions/{id}/cost">client.sessions.<a href="./src/resources/sessions/sessions.ts">cost</a>(id) -> SessionCostResponse</code>
- <code title="get /v1/sessions/{id}/events">client.sessions.<a href="./src/resources/sessions/sessions.ts">events</a>(id, { ...params }) -> SessionEventsResponse</code>
- <code title="get /v1/sessions/{id}/hls">client.sessions.<a href="./src/resources/sessions/sessions.ts">hls</a>(id) -> Response</code>
- <code title="get /v1/sessions/{id}/live-details">client.sessions.<a href="./src/resources/sessions/sessions.ts">liveDetails</a>(id) -> SessionLiveDetailsResponse</code>
- <code title="post /v1/sessions/{id}/live-stream">client.sessions.<a href="./src/resources/sessions/sessions.ts">liveStream</a>(id) -> SessionLiveStreamResponse</code>
- <code title="get /v1/sessions/{id}/logs">client.sessions.<a href="./src/resources/sessions/sessions.ts">logs</a>(id, { ...params }) -> SessionLogsResponse</code>
- <code title="post /v1/sessions/{id}/release">client.sessions.<a href="./src/resources/sessions/sessions.ts">release</a>(id) -> SessionReleaseResponse</code>
- <code title="post /v1/sessions/release">client.sessions.<a href="./src/resources/sessions/sessions.ts">releaseAll</a>({ ...params }) -> SessionReleaseAllResponse</code>
- <code title="put /v1/sessions/{id}/metadata">client.sessions.<a href="./src/resources/sessions/sessions.ts">replaceMetadata</a>(id, { ...params }) -> SessionReplaceMetadataResponse</code>
- <code title="get /v1/sessions/signals/catalog">client.sessions.<a href="./src/resources/sessions/sessions.ts">signalCatalog</a>() -> SessionSignalCatalogResponse</code>
- <code title="patch /v1/sessions/{id}/metadata">client.sessions.<a href="./src/resources/sessions/sessions.ts">updateMetadata</a>(id, { ...params }) -> SessionUpdateMetadataResponse</code>

## Captchas

Types:

- <code><a href="./src/resources/sessions/captchas.ts">CaptchaSolveResponse</a></code>
- <code><a href="./src/resources/sessions/captchas.ts">CaptchaSolveImageResponse</a></code>
- <code><a href="./src/resources/sessions/captchas.ts">CaptchaStatusResponse</a></code>

Methods:

- <code title="post /v1/sessions/{sessionId}/captchas/solve">client.sessions.captchas.<a href="./src/resources/sessions/captchas.ts">solve</a>(sessionId, { ...params }) -> CaptchaSolveResponse</code>
- <code title="post /v1/sessions/{sessionId}/captchas/solve-image">client.sessions.captchas.<a href="./src/resources/sessions/captchas.ts">solveImage</a>(sessionId, { ...params }) -> CaptchaSolveImageResponse</code>
- <code title="get /v1/sessions/{sessionId}/captchas/status">client.sessions.captchas.<a href="./src/resources/sessions/captchas.ts">status</a>(sessionId) -> CaptchaStatusResponse</code>

## CommandExecutions

Types:

- <code><a href="./src/resources/sessions/command-executions.ts">CommandExecutionRetrieveResponse</a></code>
- <code><a href="./src/resources/sessions/command-executions.ts">CommandExecutionCancelResponse</a></code>

Methods:

- <code title="get /v1/sessions/{sessionId}/commands/executions/{executionId}">client.sessions.commandExecutions.<a href="./src/resources/sessions/command-executions.ts">retrieve</a>(sessionId, executionId) -> CommandExecutionRetrieveResponse</code>
- <code title="post /v1/sessions/{sessionId}/commands/executions/{executionId}/cancel">client.sessions.commandExecutions.<a href="./src/resources/sessions/command-executions.ts">cancel</a>(sessionId, executionId) -> CommandExecutionCancelResponse</code>

## Credentials

Methods:

- <code title="get /v1/sessions/{id}/credentials">client.sessions.credentials.<a href="./src/resources/sessions/credentials.ts">list</a>(id) -> SessionCredentials</code>
- <code title="post /v1/sessions/{id}/credentials">client.sessions.credentials.<a href="./src/resources/sessions/credentials.ts">attach</a>(id, { ...params }) -> SessionCredentials</code>
- <code title="delete /v1/sessions/{id}/credentials/{credentialId}">client.sessions.credentials.<a href="./src/resources/sessions/credentials.ts">detach</a>(id, credentialId) -> SessionCredentials</code>
- <code title="delete /v1/sessions/{id}/credentials/bindings">client.sessions.credentials.<a href="./src/resources/sessions/credentials.ts">detachBinding</a>(id, { ...params }) -> SessionCredentials</code>
- <code title="put /v1/sessions/{id}/credentials">client.sessions.credentials.<a href="./src/resources/sessions/credentials.ts">replace</a>(id, { ...params }) -> SessionCredentials</code>

## Files

Methods:

- <code title="get /v1/sessions/{sessionId}/files">client.sessions.files.<a href="./src/resources/sessions/files.ts">list</a>(sessionId) -> Fileslist</code>
- <code title="delete /v1/sessions/{sessionId}/files/{path}">client.sessions.files.<a href="./src/resources/sessions/files.ts">delete</a>(sessionId, path\_) -> void</code>
- <code title="delete /v1/sessions/{sessionId}/files">client.sessions.files.<a href="./src/resources/sessions/files.ts">deleteAll</a>(sessionId) -> void</code>
- <code title="get /v1/sessions/{sessionId}/files/{path}">client.sessions.files.<a href="./src/resources/sessions/files.ts">download</a>(sessionId, path\_) -> Response</code>
- <code title="get /v1/sessions/{sessionId}/files.zip">client.sessions.files.<a href="./src/resources/sessions/files.ts">downloadArchive</a>(sessionId) -> Response</code>
- <code title="post /v1/sessions/{sessionId}/files">client.sessions.files.<a href="./src/resources/sessions/files.ts">upload</a>(sessionId, { ...params }) -> File</code>

# Vaults

Types:

- <code><a href="./src/resources/vaults.ts">Vault</a></code>
- <code><a href="./src/resources/vaults.ts">VaultList</a></code>

Methods:

- <code title="post /v1/vaults">client.vaults.<a href="./src/resources/vaults.ts">create</a>({ ...params }) -> Vault</code>
- <code title="get /v1/vaults/{id}">client.vaults.<a href="./src/resources/vaults.ts">retrieve</a>(id, { ...params }) -> Vault</code>
- <code title="patch /v1/vaults/{id}">client.vaults.<a href="./src/resources/vaults.ts">update</a>(id, { ...params }) -> Vault</code>
- <code title="get /v1/vaults">client.vaults.<a href="./src/resources/vaults.ts">list</a>({ ...params }) -> VaultList</code>
- <code title="delete /v1/vaults/{id}">client.vaults.<a href="./src/resources/vaults.ts">delete</a>(id, { ...params }) -> void</code>
