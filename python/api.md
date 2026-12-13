# Steel

Types:

```python
from steel.types import PdfResponse, ScrapeResponse, ScreenshotResponse
```

Methods:

- <code title="post /v1/pdf">client.<a href="./src/steel/_client.py">pdf</a>(\*\*<a href="src/steel/types/client_pdf_params.py">params</a>) -> <a href="./src/steel/types/pdf_response.py">PdfResponse</a></code>
- <code title="post /v1/scrape">client.<a href="./src/steel/_client.py">scrape</a>(\*\*<a href="src/steel/types/client_scrape_params.py">params</a>) -> <a href="./src/steel/types/scrape_response.py">ScrapeResponse</a></code>
- <code title="post /v1/screenshot">client.<a href="./src/steel/_client.py">screenshot</a>(\*\*<a href="src/steel/types/client_screenshot_params.py">params</a>) -> <a href="./src/steel/types/screenshot_response.py">ScreenshotResponse</a></code>

# APIKeys

Types:

```python
from steel.types import APIKey
```

Methods:

- <code title="post /v1/api-keys">client.api_keys.<a href="./src/steel/resources/api_keys.py">create</a>(\*\*<a href="src/steel/types/api_key_create_params.py">params</a>) -> <a href="./src/steel/types/api_key.py">APIKey</a></code>

# Credentials

Types:

```python
from steel.types import (
    CredentialCreateResponse,
    CredentialUpdateResponse,
    CredentialListResponse,
    CredentialDeleteResponse,
)
```

Methods:

- <code title="post /v1/credentials">client.credentials.<a href="./src/steel/resources/credentials.py">create</a>(\*\*<a href="src/steel/types/credential_create_params.py">params</a>) -> <a href="./src/steel/types/credential_create_response.py">CredentialCreateResponse</a></code>
- <code title="put /v1/credentials">client.credentials.<a href="./src/steel/resources/credentials.py">update</a>(\*\*<a href="src/steel/types/credential_update_params.py">params</a>) -> <a href="./src/steel/types/credential_update_response.py">CredentialUpdateResponse</a></code>
- <code title="get /v1/credentials">client.credentials.<a href="./src/steel/resources/credentials.py">list</a>(\*\*<a href="src/steel/types/credential_list_params.py">params</a>) -> <a href="./src/steel/types/credential_list_response.py">CredentialListResponse</a></code>
- <code title="delete /v1/credentials">client.credentials.<a href="./src/steel/resources/credentials.py">delete</a>(\*\*<a href="src/steel/types/credential_delete_params.py">params</a>) -> <a href="./src/steel/types/credential_delete_response.py">CredentialDeleteResponse</a></code>

# Extensions

Types:

```python
from steel.types import (
    ExtensionUpdateResponse,
    ExtensionListResponse,
    ExtensionDeleteResponse,
    ExtensionDeleteAllResponse,
    ExtensionUploadResponse,
)
```

Methods:

- <code title="put /v1/extensions/{extensionId}">client.extensions.<a href="./src/steel/resources/extensions.py">update</a>(extension_id, \*\*<a href="src/steel/types/extension_update_params.py">params</a>) -> <a href="./src/steel/types/extension_update_response.py">ExtensionUpdateResponse</a></code>
- <code title="get /v1/extensions">client.extensions.<a href="./src/steel/resources/extensions.py">list</a>() -> <a href="./src/steel/types/extension_list_response.py">ExtensionListResponse</a></code>
- <code title="delete /v1/extensions/{extensionId}">client.extensions.<a href="./src/steel/resources/extensions.py">delete</a>(extension_id) -> <a href="./src/steel/types/extension_delete_response.py">ExtensionDeleteResponse</a></code>
- <code title="delete /v1/extensions">client.extensions.<a href="./src/steel/resources/extensions.py">delete_all</a>() -> <a href="./src/steel/types/extension_delete_all_response.py">ExtensionDeleteAllResponse</a></code>
- <code title="get /v1/extensions/{extensionId}">client.extensions.<a href="./src/steel/resources/extensions.py">download</a>(extension_id) -> BinaryAPIResponse</code>
- <code title="post /v1/extensions">client.extensions.<a href="./src/steel/resources/extensions.py">upload</a>(\*\*<a href="src/steel/types/extension_upload_params.py">params</a>) -> <a href="./src/steel/types/extension_upload_response.py">ExtensionUploadResponse</a></code>

# Files

Types:

```python
from steel.types import File, Fileslist
```

Methods:

- <code title="get /v1/files">client.files.<a href="./src/steel/resources/files.py">list</a>() -> <a href="./src/steel/types/fileslist.py">Fileslist</a></code>
- <code title="delete /v1/files/{path}">client.files.<a href="./src/steel/resources/files.py">delete</a>(path) -> None</code>
- <code title="get /v1/files/{path}">client.files.<a href="./src/steel/resources/files.py">download</a>(path) -> BinaryAPIResponse</code>
- <code title="post /v1/files">client.files.<a href="./src/steel/resources/files.py">upload</a>(\*\*<a href="src/steel/types/file_upload_params.py">params</a>) -> <a href="./src/steel/types/file.py">File</a></code>

# Profiles

Types:

```python
from steel.types import (
    ProfileCreateResponse,
    ProfileUpdateResponse,
    ProfileListResponse,
    ProfileDeleteResponse,
    ProfileGetResponse,
)
```

Methods:

- <code title="post /v1/profiles">client.profiles.<a href="./src/steel/resources/profiles.py">create</a>(\*\*<a href="src/steel/types/profile_create_params.py">params</a>) -> <a href="./src/steel/types/profile_create_response.py">ProfileCreateResponse</a></code>
- <code title="patch /v1/profiles/{id}">client.profiles.<a href="./src/steel/resources/profiles.py">update</a>(id, \*\*<a href="src/steel/types/profile_update_params.py">params</a>) -> <a href="./src/steel/types/profile_update_response.py">ProfileUpdateResponse</a></code>
- <code title="get /v1/profiles">client.profiles.<a href="./src/steel/resources/profiles.py">list</a>(\*\*<a href="src/steel/types/profile_list_params.py">params</a>) -> <a href="./src/steel/types/profile_list_response.py">ProfileListResponse</a></code>
- <code title="delete /v1/profiles/{id}">client.profiles.<a href="./src/steel/resources/profiles.py">delete</a>(id, \*\*<a href="src/steel/types/profile_delete_params.py">params</a>) -> <a href="./src/steel/types/profile_delete_response.py">ProfileDeleteResponse</a></code>
- <code title="get /v1/profiles/{id}">client.profiles.<a href="./src/steel/resources/profiles.py">get</a>(id, \*\*<a href="src/steel/types/profile_get_params.py">params</a>) -> <a href="./src/steel/types/profile_get_response.py">ProfileGetResponse</a></code>

# Projects

Types:

```python
from steel.types import Project, ProjectsList
```

Methods:

- <code title="get /v1/projects/{id}">client.projects.<a href="./src/steel/resources/projects.py">retrieve</a>(id) -> <a href="./src/steel/types/project.py">Project</a></code>
- <code title="get /v1/projects">client.projects.<a href="./src/steel/resources/projects.py">list</a>() -> <a href="./src/steel/types/projects_list.py">ProjectsList</a></code>

# SecretConnections

Types:

```python
from steel.types import (
    SecretConnectionCreateResponse,
    SecretConnectionRetrieveResponse,
    SecretConnectionUpdateResponse,
    SecretConnectionListResponse,
)
```

Methods:

- <code title="post /v1/secret-connections">client.secret_connections.<a href="./src/steel/resources/secret_connections.py">create</a>(\*\*<a href="src/steel/types/secret_connection_create_params.py">params</a>) -> <a href="./src/steel/types/secret_connection_create_response.py">SecretConnectionCreateResponse</a></code>
- <code title="get /v1/secret-connections/{id}">client.secret_connections.<a href="./src/steel/resources/secret_connections.py">retrieve</a>(id, \*\*<a href="src/steel/types/secret_connection_retrieve_params.py">params</a>) -> <a href="./src/steel/types/secret_connection_retrieve_response.py">SecretConnectionRetrieveResponse</a></code>
- <code title="patch /v1/secret-connections/{id}">client.secret_connections.<a href="./src/steel/resources/secret_connections.py">update</a>(id, \*\*<a href="src/steel/types/secret_connection_update_params.py">params</a>) -> <a href="./src/steel/types/secret_connection_update_response.py">SecretConnectionUpdateResponse</a></code>
- <code title="get /v1/secret-connections">client.secret_connections.<a href="./src/steel/resources/secret_connections.py">list</a>(\*\*<a href="src/steel/types/secret_connection_list_params.py">params</a>) -> <a href="./src/steel/types/secret_connection_list_response.py">SecretConnectionListResponse</a></code>
- <code title="delete /v1/secret-connections/{id}">client.secret_connections.<a href="./src/steel/resources/secret_connections.py">delete</a>(id, \*\*<a href="src/steel/types/secret_connection_delete_params.py">params</a>) -> None</code>
- <code title="post /v1/secret-connections/{id}/test">client.secret_connections.<a href="./src/steel/resources/secret_connections.py">test</a>(id, \*\*<a href="src/steel/types/secret_connection_test_params.py">params</a>) -> None</code>

# Sessions

Types:

```python
from steel.types import (
    Command,
    CommandDialog,
    CommandErrorInfo,
    CommandExpectation,
    CommandFrame,
    CommandHeld,
    CommandLocator,
    CommandResult,
    CommandTarget,
    Session,
    SessionContext,
    SessionCredentials,
    Sessionslist,
    SessionAgentTracesResponse,
    SessionCommandsResponse,
    SessionComputerResponse,
    SessionCostResponse,
    SessionEventsResponse,
    SessionLiveDetailsResponse,
    SessionLiveStreamResponse,
    SessionLogsResponse,
    SessionReleaseResponse,
    SessionReleaseAllResponse,
    SessionReplaceMetadataResponse,
    SessionSignalCatalogResponse,
    SessionUpdateMetadataResponse,
)
```

Methods:

- <code title="post /v1/sessions">client.sessions.<a href="./src/steel/resources/sessions/sessions.py">create</a>(\*\*<a href="src/steel/types/session_create_params.py">params</a>) -> <a href="./src/steel/types/session.py">Session</a></code>
- <code title="get /v1/sessions/{id}">client.sessions.<a href="./src/steel/resources/sessions/sessions.py">retrieve</a>(id) -> <a href="./src/steel/types/session.py">Session</a></code>
- <code title="get /v1/sessions">client.sessions.<a href="./src/steel/resources/sessions/sessions.py">list</a>(\*\*<a href="src/steel/types/session_list_params.py">params</a>) -> SyncSessionsCursor[Session]</code>
- <code title="get /v1/sessions/{id}/agent-traces">client.sessions.<a href="./src/steel/resources/sessions/sessions.py">agent_traces</a>(id, \*\*<a href="src/steel/types/session_agent_traces_params.py">params</a>) -> <a href="./src/steel/types/session_agent_traces_response.py">SessionAgentTracesResponse</a></code>
- <code title="post /v1/sessions/{sessionId}/commands">client.sessions.<a href="./src/steel/resources/sessions/sessions.py">commands</a>(session_id, \*\*<a href="src/steel/types/session_commands_params.py">params</a>) -> <a href="./src/steel/types/session_commands_response.py">SessionCommandsResponse</a></code>
- <code title="post /v1/sessions/{sessionId}/computer">client.sessions.<a href="./src/steel/resources/sessions/sessions.py">computer</a>(session_id, \*\*<a href="src/steel/types/session_computer_params.py">params</a>) -> <a href="./src/steel/types/session_computer_response.py">SessionComputerResponse</a></code>
- <code title="get /v1/sessions/{id}/context">client.sessions.<a href="./src/steel/resources/sessions/sessions.py">context</a>(id) -> <a href="./src/steel/types/session_context.py">SessionContext</a></code>
- <code title="get /v1/sessions/{id}/cost">client.sessions.<a href="./src/steel/resources/sessions/sessions.py">cost</a>(id) -> <a href="./src/steel/types/session_cost_response.py">SessionCostResponse</a></code>
- <code title="get /v1/sessions/{id}/events">client.sessions.<a href="./src/steel/resources/sessions/sessions.py">events</a>(id, \*\*<a href="src/steel/types/session_events_params.py">params</a>) -> <a href="./src/steel/types/session_events_response.py">SessionEventsResponse</a></code>
- <code title="get /v1/sessions/{id}/hls">client.sessions.<a href="./src/steel/resources/sessions/sessions.py">hls</a>(id) -> BinaryAPIResponse</code>
- <code title="get /v1/sessions/{id}/live-details">client.sessions.<a href="./src/steel/resources/sessions/sessions.py">live_details</a>(id) -> <a href="./src/steel/types/session_live_details_response.py">SessionLiveDetailsResponse</a></code>
- <code title="post /v1/sessions/{id}/live-stream">client.sessions.<a href="./src/steel/resources/sessions/sessions.py">live_stream</a>(id) -> <a href="./src/steel/types/session_live_stream_response.py">SessionLiveStreamResponse</a></code>
- <code title="get /v1/sessions/{id}/logs">client.sessions.<a href="./src/steel/resources/sessions/sessions.py">logs</a>(id, \*\*<a href="src/steel/types/session_logs_params.py">params</a>) -> <a href="./src/steel/types/session_logs_response.py">SessionLogsResponse</a></code>
- <code title="post /v1/sessions/{id}/release">client.sessions.<a href="./src/steel/resources/sessions/sessions.py">release</a>(id) -> <a href="./src/steel/types/session_release_response.py">SessionReleaseResponse</a></code>
- <code title="post /v1/sessions/release">client.sessions.<a href="./src/steel/resources/sessions/sessions.py">release_all</a>(\*\*<a href="src/steel/types/session_release_all_params.py">params</a>) -> <a href="./src/steel/types/session_release_all_response.py">SessionReleaseAllResponse</a></code>
- <code title="put /v1/sessions/{id}/metadata">client.sessions.<a href="./src/steel/resources/sessions/sessions.py">replace_metadata</a>(id, \*\*<a href="src/steel/types/session_replace_metadata_params.py">params</a>) -> <a href="./src/steel/types/session_replace_metadata_response.py">SessionReplaceMetadataResponse</a></code>
- <code title="get /v1/sessions/signals/catalog">client.sessions.<a href="./src/steel/resources/sessions/sessions.py">signal_catalog</a>() -> <a href="./src/steel/types/session_signal_catalog_response.py">SessionSignalCatalogResponse</a></code>
- <code title="patch /v1/sessions/{id}/metadata">client.sessions.<a href="./src/steel/resources/sessions/sessions.py">update_metadata</a>(id, \*\*<a href="src/steel/types/session_update_metadata_params.py">params</a>) -> <a href="./src/steel/types/session_update_metadata_response.py">SessionUpdateMetadataResponse</a></code>

## Captchas

Types:

```python
from steel.types.sessions import (
    CaptchaSolveResponse,
    CaptchaSolveImageResponse,
    CaptchaStatusResponse,
)
```

Methods:

- <code title="post /v1/sessions/{sessionId}/captchas/solve">client.sessions.captchas.<a href="./src/steel/resources/sessions/captchas.py">solve</a>(session_id, \*\*<a href="src/steel/types/sessions/captcha_solve_params.py">params</a>) -> <a href="./src/steel/types/sessions/captcha_solve_response.py">CaptchaSolveResponse</a></code>
- <code title="post /v1/sessions/{sessionId}/captchas/solve-image">client.sessions.captchas.<a href="./src/steel/resources/sessions/captchas.py">solve_image</a>(session_id, \*\*<a href="src/steel/types/sessions/captcha_solve_image_params.py">params</a>) -> <a href="./src/steel/types/sessions/captcha_solve_image_response.py">CaptchaSolveImageResponse</a></code>
- <code title="get /v1/sessions/{sessionId}/captchas/status">client.sessions.captchas.<a href="./src/steel/resources/sessions/captchas.py">status</a>(session_id) -> <a href="./src/steel/types/sessions/captcha_status_response.py">CaptchaStatusResponse</a></code>

## CommandExecutions

Types:

```python
from steel.types.sessions import CommandExecutionRetrieveResponse, CommandExecutionCancelResponse
```

Methods:

- <code title="get /v1/sessions/{sessionId}/commands/executions/{executionId}">client.sessions.command_executions.<a href="./src/steel/resources/sessions/command_executions.py">retrieve</a>(execution_id, \*, session_id) -> <a href="./src/steel/types/sessions/command_execution_retrieve_response.py">CommandExecutionRetrieveResponse</a></code>
- <code title="post /v1/sessions/{sessionId}/commands/executions/{executionId}/cancel">client.sessions.command_executions.<a href="./src/steel/resources/sessions/command_executions.py">cancel</a>(execution_id, \*, session_id) -> <a href="./src/steel/types/sessions/command_execution_cancel_response.py">CommandExecutionCancelResponse</a></code>

## Credentials

Methods:

- <code title="get /v1/sessions/{id}/credentials">client.sessions.credentials.<a href="./src/steel/resources/sessions/credentials.py">list</a>(id) -> <a href="./src/steel/types/session_credentials.py">SessionCredentials</a></code>
- <code title="post /v1/sessions/{id}/credentials">client.sessions.credentials.<a href="./src/steel/resources/sessions/credentials.py">attach</a>(id, \*\*<a href="src/steel/types/sessions/credential_attach_params.py">params</a>) -> <a href="./src/steel/types/session_credentials.py">SessionCredentials</a></code>
- <code title="delete /v1/sessions/{id}/credentials/{credentialId}">client.sessions.credentials.<a href="./src/steel/resources/sessions/credentials.py">detach</a>(credential_id, \*, id) -> <a href="./src/steel/types/session_credentials.py">SessionCredentials</a></code>
- <code title="delete /v1/sessions/{id}/credentials/bindings">client.sessions.credentials.<a href="./src/steel/resources/sessions/credentials.py">detach_binding</a>(id, \*\*<a href="src/steel/types/sessions/credential_detach_binding_params.py">params</a>) -> <a href="./src/steel/types/session_credentials.py">SessionCredentials</a></code>
- <code title="put /v1/sessions/{id}/credentials">client.sessions.credentials.<a href="./src/steel/resources/sessions/credentials.py">replace</a>(id, \*\*<a href="src/steel/types/sessions/credential_replace_params.py">params</a>) -> <a href="./src/steel/types/session_credentials.py">SessionCredentials</a></code>

## Files

Methods:

- <code title="get /v1/sessions/{sessionId}/files">client.sessions.files.<a href="./src/steel/resources/sessions/files.py">list</a>(session_id) -> <a href="./src/steel/types/fileslist.py">Fileslist</a></code>
- <code title="delete /v1/sessions/{sessionId}/files/{path}">client.sessions.files.<a href="./src/steel/resources/sessions/files.py">delete</a>(path, \*, session_id) -> None</code>
- <code title="delete /v1/sessions/{sessionId}/files">client.sessions.files.<a href="./src/steel/resources/sessions/files.py">delete_all</a>(session_id) -> None</code>
- <code title="get /v1/sessions/{sessionId}/files/{path}">client.sessions.files.<a href="./src/steel/resources/sessions/files.py">download</a>(path, \*, session_id) -> BinaryAPIResponse</code>
- <code title="get /v1/sessions/{sessionId}/files.zip">client.sessions.files.<a href="./src/steel/resources/sessions/files.py">download_archive</a>(session_id) -> BinaryAPIResponse</code>
- <code title="post /v1/sessions/{sessionId}/files">client.sessions.files.<a href="./src/steel/resources/sessions/files.py">upload</a>(session_id, \*\*<a href="src/steel/types/sessions/file_upload_params.py">params</a>) -> <a href="./src/steel/types/file.py">File</a></code>

# Vaults

Types:

```python
from steel.types import Vault, VaultList
```

Methods:

- <code title="post /v1/vaults">client.vaults.<a href="./src/steel/resources/vaults.py">create</a>(\*\*<a href="src/steel/types/vault_create_params.py">params</a>) -> <a href="./src/steel/types/vault.py">Vault</a></code>
- <code title="get /v1/vaults/{id}">client.vaults.<a href="./src/steel/resources/vaults.py">retrieve</a>(id, \*\*<a href="src/steel/types/vault_retrieve_params.py">params</a>) -> <a href="./src/steel/types/vault.py">Vault</a></code>
- <code title="patch /v1/vaults/{id}">client.vaults.<a href="./src/steel/resources/vaults.py">update</a>(id, \*\*<a href="src/steel/types/vault_update_params.py">params</a>) -> <a href="./src/steel/types/vault.py">Vault</a></code>
- <code title="get /v1/vaults">client.vaults.<a href="./src/steel/resources/vaults.py">list</a>(\*\*<a href="src/steel/types/vault_list_params.py">params</a>) -> <a href="./src/steel/types/vault_list.py">VaultList</a></code>
- <code title="delete /v1/vaults/{id}">client.vaults.<a href="./src/steel/resources/vaults.py">delete</a>(id, \*\*<a href="src/steel/types/vault_delete_params.py">params</a>) -> None</code>
