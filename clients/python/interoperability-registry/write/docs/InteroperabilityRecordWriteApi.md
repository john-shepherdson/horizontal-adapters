# interoperability_registry_python_client_write.InteroperabilityRecordWriteApi

All URIs are relative to *https://providers.sandbox.eosc-beyond.eu/api*

Method | HTTP request | Description
------------- | ------------- | -------------
[**add3**](InteroperabilityRecordWriteApi.md#add3) | **POST** /interoperabilityRecord | Creates a new Interoperability Record.
[**add8**](InteroperabilityRecordWriteApi.md#add8) | **POST** /interoperabilityRecord/addInteroperabilityRecordBundle | 
[**add_bulk5**](InteroperabilityRecordWriteApi.md#add_bulk5) | **POST** /interoperabilityRecord/addBulk | 
[**add_draft_interoperability_record**](InteroperabilityRecordWriteApi.md#add_draft_interoperability_record) | **POST** /interoperabilityRecord/draft | 
[**audit_resource1**](InteroperabilityRecordWriteApi.md#audit_resource1) | **PATCH** /interoperabilityRecord/auditResource/{prefix}/{suffix} | 
[**delete4**](InteroperabilityRecordWriteApi.md#delete4) | **DELETE** /interoperabilityRecord/{prefix}/{suffix} | 
[**delete_draft_interoperability_record**](InteroperabilityRecordWriteApi.md#delete_draft_interoperability_record) | **DELETE** /interoperabilityRecord/draft/{prefix}/{suffix} | 
[**set_active3**](InteroperabilityRecordWriteApi.md#set_active3) | **PATCH** /interoperabilityRecord/publish/{prefix}/{suffix} | 
[**suspend_interoperability_record**](InteroperabilityRecordWriteApi.md#suspend_interoperability_record) | **PUT** /interoperabilityRecord/suspend | Suspends a specific Interoperability Record.
[**transform_to_interoperability_record**](InteroperabilityRecordWriteApi.md#transform_to_interoperability_record) | **PUT** /interoperabilityRecord/draft/transform | 
[**update4**](InteroperabilityRecordWriteApi.md#update4) | **PUT** /interoperabilityRecord | Updates the InteroperabilityRecord with the given id.
[**update5**](InteroperabilityRecordWriteApi.md#update5) | **PUT** /interoperabilityRecord/updateInteroperabilityRecordBundle | 
[**update_draft_interoperability_record**](InteroperabilityRecordWriteApi.md#update_draft_interoperability_record) | **PUT** /interoperabilityRecord/draft | 
[**validate4**](InteroperabilityRecordWriteApi.md#validate4) | **POST** /interoperabilityRecord/validate | Validates the Interoperability Record without actually changing the repository.
[**verify**](InteroperabilityRecordWriteApi.md#verify) | **PATCH** /interoperabilityRecord/verify/{prefix}/{suffix} | 


# **add3**
> InteroperabilityRecord add3(interoperability_record)

Creates a new Interoperability Record.

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_write
from interoperability_registry_python_client_write.models.interoperability_record import InteroperabilityRecord
from interoperability_registry_python_client_write.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_write.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_write.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_write.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_write.InteroperabilityRecordWriteApi(api_client)
    interoperability_record = interoperability_registry_python_client_write.InteroperabilityRecord() # InteroperabilityRecord | 

    try:
        # Creates a new Interoperability Record.
        api_response = api_instance.add3(interoperability_record)
        print("The response of InteroperabilityRecordWriteApi->add3:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordWriteApi->add3: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **interoperability_record** | [**InteroperabilityRecord**](InteroperabilityRecord.md)|  | 

### Return type

[**InteroperabilityRecord**](InteroperabilityRecord.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **add8**
> InteroperabilityRecordBundle add8(interoperability_record_bundle)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_write
from interoperability_registry_python_client_write.models.interoperability_record_bundle import InteroperabilityRecordBundle
from interoperability_registry_python_client_write.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_write.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_write.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_write.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_write.InteroperabilityRecordWriteApi(api_client)
    interoperability_record_bundle = interoperability_registry_python_client_write.InteroperabilityRecordBundle() # InteroperabilityRecordBundle | 

    try:
        api_response = api_instance.add8(interoperability_record_bundle)
        print("The response of InteroperabilityRecordWriteApi->add8:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordWriteApi->add8: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **interoperability_record_bundle** | [**InteroperabilityRecordBundle**](InteroperabilityRecordBundle.md)|  | 

### Return type

[**InteroperabilityRecordBundle**](InteroperabilityRecordBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **add_bulk5**
> add_bulk5(interoperability_record_bundle)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_write
from interoperability_registry_python_client_write.models.interoperability_record_bundle import InteroperabilityRecordBundle
from interoperability_registry_python_client_write.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_write.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_write.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_write.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_write.InteroperabilityRecordWriteApi(api_client)
    interoperability_record_bundle = [interoperability_registry_python_client_write.InteroperabilityRecordBundle()] # List[InteroperabilityRecordBundle] | 

    try:
        api_instance.add_bulk5(interoperability_record_bundle)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordWriteApi->add_bulk5: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **interoperability_record_bundle** | [**List[InteroperabilityRecordBundle]**](InteroperabilityRecordBundle.md)|  | 

### Return type

void (empty response body)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: Not defined

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **add_draft_interoperability_record**
> InteroperabilityRecord add_draft_interoperability_record(interoperability_record)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_write
from interoperability_registry_python_client_write.models.interoperability_record import InteroperabilityRecord
from interoperability_registry_python_client_write.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_write.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_write.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_write.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_write.InteroperabilityRecordWriteApi(api_client)
    interoperability_record = interoperability_registry_python_client_write.InteroperabilityRecord() # InteroperabilityRecord | 

    try:
        api_response = api_instance.add_draft_interoperability_record(interoperability_record)
        print("The response of InteroperabilityRecordWriteApi->add_draft_interoperability_record:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordWriteApi->add_draft_interoperability_record: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **interoperability_record** | [**InteroperabilityRecord**](InteroperabilityRecord.md)|  | 

### Return type

[**InteroperabilityRecord**](InteroperabilityRecord.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **audit_resource1**
> InteroperabilityRecordBundle audit_resource1(prefix, suffix, catalogue_id, action_type, comment=comment)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_write
from interoperability_registry_python_client_write.models.interoperability_record_bundle import InteroperabilityRecordBundle
from interoperability_registry_python_client_write.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_write.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_write.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_write.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_write.InteroperabilityRecordWriteApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    catalogue_id = 'catalogue_id_example' # str | 
    action_type = 'action_type_example' # str | 
    comment = 'comment_example' # str |  (optional)

    try:
        api_response = api_instance.audit_resource1(prefix, suffix, catalogue_id, action_type, comment=comment)
        print("The response of InteroperabilityRecordWriteApi->audit_resource1:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordWriteApi->audit_resource1: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **catalogue_id** | **str**|  | 
 **action_type** | **str**|  | 
 **comment** | **str**|  | [optional] 

### Return type

[**InteroperabilityRecordBundle**](InteroperabilityRecordBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **delete4**
> InteroperabilityRecord delete4(prefix, suffix, catalogue_id=catalogue_id)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_write
from interoperability_registry_python_client_write.models.interoperability_record import InteroperabilityRecord
from interoperability_registry_python_client_write.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_write.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_write.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_write.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_write.InteroperabilityRecordWriteApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    catalogue_id = 'eosc' # str |  (optional) (default to 'eosc')

    try:
        api_response = api_instance.delete4(prefix, suffix, catalogue_id=catalogue_id)
        print("The response of InteroperabilityRecordWriteApi->delete4:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordWriteApi->delete4: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **catalogue_id** | **str**|  | [optional] [default to &#39;eosc&#39;]

### Return type

[**InteroperabilityRecord**](InteroperabilityRecord.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **delete_draft_interoperability_record**
> InteroperabilityRecord delete_draft_interoperability_record(prefix, suffix)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_write
from interoperability_registry_python_client_write.models.interoperability_record import InteroperabilityRecord
from interoperability_registry_python_client_write.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_write.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_write.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_write.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_write.InteroperabilityRecordWriteApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'

    try:
        api_response = api_instance.delete_draft_interoperability_record(prefix, suffix)
        print("The response of InteroperabilityRecordWriteApi->delete_draft_interoperability_record:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordWriteApi->delete_draft_interoperability_record: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 

### Return type

[**InteroperabilityRecord**](InteroperabilityRecord.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **set_active3**
> InteroperabilityRecordBundle set_active3(prefix, suffix, active)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_write
from interoperability_registry_python_client_write.models.interoperability_record_bundle import InteroperabilityRecordBundle
from interoperability_registry_python_client_write.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_write.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_write.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_write.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_write.InteroperabilityRecordWriteApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    active = True # bool | 

    try:
        api_response = api_instance.set_active3(prefix, suffix, active)
        print("The response of InteroperabilityRecordWriteApi->set_active3:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordWriteApi->set_active3: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **active** | **bool**|  | 

### Return type

[**InteroperabilityRecordBundle**](InteroperabilityRecordBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **suspend_interoperability_record**
> InteroperabilityRecordBundle suspend_interoperability_record(interoperability_record_id, catalogue_id, suspend)

Suspends a specific Interoperability Record.

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_write
from interoperability_registry_python_client_write.models.interoperability_record_bundle import InteroperabilityRecordBundle
from interoperability_registry_python_client_write.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_write.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_write.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_write.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_write.InteroperabilityRecordWriteApi(api_client)
    interoperability_record_id = 'interoperability_record_id_example' # str | 
    catalogue_id = 'catalogue_id_example' # str | 
    suspend = True # bool | 

    try:
        # Suspends a specific Interoperability Record.
        api_response = api_instance.suspend_interoperability_record(interoperability_record_id, catalogue_id, suspend)
        print("The response of InteroperabilityRecordWriteApi->suspend_interoperability_record:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordWriteApi->suspend_interoperability_record: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **interoperability_record_id** | **str**|  | 
 **catalogue_id** | **str**|  | 
 **suspend** | **bool**|  | 

### Return type

[**InteroperabilityRecordBundle**](InteroperabilityRecordBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **transform_to_interoperability_record**
> InteroperabilityRecord transform_to_interoperability_record(interoperability_record)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_write
from interoperability_registry_python_client_write.models.interoperability_record import InteroperabilityRecord
from interoperability_registry_python_client_write.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_write.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_write.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_write.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_write.InteroperabilityRecordWriteApi(api_client)
    interoperability_record = interoperability_registry_python_client_write.InteroperabilityRecord() # InteroperabilityRecord | 

    try:
        api_response = api_instance.transform_to_interoperability_record(interoperability_record)
        print("The response of InteroperabilityRecordWriteApi->transform_to_interoperability_record:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordWriteApi->transform_to_interoperability_record: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **interoperability_record** | [**InteroperabilityRecord**](InteroperabilityRecord.md)|  | 

### Return type

[**InteroperabilityRecord**](InteroperabilityRecord.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **update4**
> InteroperabilityRecord update4(interoperability_record)

Updates the InteroperabilityRecord with the given id.

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_write
from interoperability_registry_python_client_write.models.interoperability_record import InteroperabilityRecord
from interoperability_registry_python_client_write.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_write.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_write.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_write.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_write.InteroperabilityRecordWriteApi(api_client)
    interoperability_record = interoperability_registry_python_client_write.InteroperabilityRecord() # InteroperabilityRecord | 

    try:
        # Updates the InteroperabilityRecord with the given id.
        api_response = api_instance.update4(interoperability_record)
        print("The response of InteroperabilityRecordWriteApi->update4:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordWriteApi->update4: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **interoperability_record** | [**InteroperabilityRecord**](InteroperabilityRecord.md)|  | 

### Return type

[**InteroperabilityRecord**](InteroperabilityRecord.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **update5**
> InteroperabilityRecordBundle update5(interoperability_record_bundle)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_write
from interoperability_registry_python_client_write.models.interoperability_record_bundle import InteroperabilityRecordBundle
from interoperability_registry_python_client_write.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_write.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_write.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_write.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_write.InteroperabilityRecordWriteApi(api_client)
    interoperability_record_bundle = interoperability_registry_python_client_write.InteroperabilityRecordBundle() # InteroperabilityRecordBundle | 

    try:
        api_response = api_instance.update5(interoperability_record_bundle)
        print("The response of InteroperabilityRecordWriteApi->update5:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordWriteApi->update5: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **interoperability_record_bundle** | [**InteroperabilityRecordBundle**](InteroperabilityRecordBundle.md)|  | 

### Return type

[**InteroperabilityRecordBundle**](InteroperabilityRecordBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **update_draft_interoperability_record**
> InteroperabilityRecord update_draft_interoperability_record(interoperability_record)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_write
from interoperability_registry_python_client_write.models.interoperability_record import InteroperabilityRecord
from interoperability_registry_python_client_write.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_write.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_write.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_write.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_write.InteroperabilityRecordWriteApi(api_client)
    interoperability_record = interoperability_registry_python_client_write.InteroperabilityRecord() # InteroperabilityRecord | 

    try:
        api_response = api_instance.update_draft_interoperability_record(interoperability_record)
        print("The response of InteroperabilityRecordWriteApi->update_draft_interoperability_record:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordWriteApi->update_draft_interoperability_record: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **interoperability_record** | [**InteroperabilityRecord**](InteroperabilityRecord.md)|  | 

### Return type

[**InteroperabilityRecord**](InteroperabilityRecord.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **validate4**
> validate4(interoperability_record)

Validates the Interoperability Record without actually changing the repository.

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_write
from interoperability_registry_python_client_write.models.interoperability_record import InteroperabilityRecord
from interoperability_registry_python_client_write.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_write.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_write.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_write.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_write.InteroperabilityRecordWriteApi(api_client)
    interoperability_record = interoperability_registry_python_client_write.InteroperabilityRecord() # InteroperabilityRecord | 

    try:
        # Validates the Interoperability Record without actually changing the repository.
        api_instance.validate4(interoperability_record)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordWriteApi->validate4: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **interoperability_record** | [**InteroperabilityRecord**](InteroperabilityRecord.md)|  | 

### Return type

void (empty response body)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: Not defined

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **verify**
> InteroperabilityRecordBundle verify(prefix, suffix, active=active, status=status)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_write
from interoperability_registry_python_client_write.models.interoperability_record_bundle import InteroperabilityRecordBundle
from interoperability_registry_python_client_write.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_write.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_write.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_write.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_write.InteroperabilityRecordWriteApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    active = True # bool |  (optional)
    status = 'status_example' # str |  (optional)

    try:
        api_response = api_instance.verify(prefix, suffix, active=active, status=status)
        print("The response of InteroperabilityRecordWriteApi->verify:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordWriteApi->verify: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **active** | **bool**|  | [optional] 
 **status** | **str**|  | [optional] 

### Return type

[**InteroperabilityRecordBundle**](InteroperabilityRecordBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

