# interoperability_registry_python_client_read.InteroperabilityRecordReadApi

All URIs are relative to *https://providers.sandbox.eosc-beyond.eu/api*

Method | HTTP request | Description
------------- | ------------- | -------------
[**get_all12**](InteroperabilityRecordReadApi.md#get_all12) | **GET** /interoperabilityRecord/all | Get all Interoperability Records
[**get_all_bundles11**](InteroperabilityRecordReadApi.md#get_all_bundles11) | **GET** /interoperabilityRecord/bundle/all | Get all Interoperability Record Bundles
[**get_all_interoperability_record_related_resources**](InteroperabilityRecordReadApi.md#get_all_interoperability_record_related_resources) | **GET** /interoperabilityRecord/relatedResources/{prefix}/{suffix} | Returns the Related Resources of a specific Interoperability Record given its id.
[**get_draft_interoperability_record**](InteroperabilityRecordReadApi.md#get_draft_interoperability_record) | **GET** /interoperabilityRecord/draft/{prefix}/{suffix} | 
[**get_interoperability_record**](InteroperabilityRecordReadApi.md#get_interoperability_record) | **GET** /interoperabilityRecord/{prefix}/{suffix} | Returns the Interoperability Record with the given id.
[**get_interoperability_record_bundle**](InteroperabilityRecordReadApi.md#get_interoperability_record_bundle) | **GET** /interoperabilityRecord/bundle/{prefix}/{suffix} | 
[**get_interoperability_records_by_provider**](InteroperabilityRecordReadApi.md#get_interoperability_records_by_provider) | **GET** /interoperabilityRecord/byProvider/{prefix}/{suffix} | 
[**get_my_draft_interoperability_records**](InteroperabilityRecordReadApi.md#get_my_draft_interoperability_records) | **GET** /interoperabilityRecord/draft/getMyDraftInteroperabilityRecords | 
[**get_my_interoperability_records**](InteroperabilityRecordReadApi.md#get_my_interoperability_records) | **GET** /interoperabilityRecord/getMyInteroperabilityRecords | 
[**logging_info_history3**](InteroperabilityRecordReadApi.md#logging_info_history3) | **GET** /interoperabilityRecord/loggingInfoHistory/{prefix}/{suffix} | 


# **get_all12**
> PagingInteroperabilityRecord get_all12(suspended=suspended, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order, catalogue=catalogue)

Get all Interoperability Records

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_read
from interoperability_registry_python_client_read.models.paging_interoperability_record import PagingInteroperabilityRecord
from interoperability_registry_python_client_read.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_read.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_read.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_read.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_read.InteroperabilityRecordReadApi(api_client)
    suspended = False # bool | Suspended (optional) (default to False)
    keyword = 'keyword_example' # str | Keyword to refine the search (optional)
    var_from = '0' # str | Starting index in the result set (optional) (default to '0')
    quantity = '10' # str | Quantity to be fetched (optional) (default to '10')
    sort = 'sort_example' # str | Field to use for sorting (optional)
    order = asc # str | Order of results (optional) (default to asc)
    catalogue = 'catalogue_example' # str | Catalogue ID (optional)

    try:
        # Get all Interoperability Records
        api_response = api_instance.get_all12(suspended=suspended, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order, catalogue=catalogue)
        print("The response of InteroperabilityRecordReadApi->get_all12:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordReadApi->get_all12: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **suspended** | **bool**| Suspended | [optional] [default to False]
 **keyword** | **str**| Keyword to refine the search | [optional] 
 **var_from** | **str**| Starting index in the result set | [optional] [default to &#39;0&#39;]
 **quantity** | **str**| Quantity to be fetched | [optional] [default to &#39;10&#39;]
 **sort** | **str**| Field to use for sorting | [optional] 
 **order** | **str**| Order of results | [optional] [default to asc]
 **catalogue** | **str**| Catalogue ID | [optional] 

### Return type

[**PagingInteroperabilityRecord**](PagingInteroperabilityRecord.md)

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

# **get_all_bundles11**
> PagingInteroperabilityRecordBundle get_all_bundles11(suspended=suspended, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order, catalogue=catalogue)

Get all Interoperability Record Bundles

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_read
from interoperability_registry_python_client_read.models.paging_interoperability_record_bundle import PagingInteroperabilityRecordBundle
from interoperability_registry_python_client_read.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_read.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_read.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_read.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_read.InteroperabilityRecordReadApi(api_client)
    suspended = False # bool | Suspended (optional) (default to False)
    keyword = 'keyword_example' # str | Keyword to refine the search (optional)
    var_from = '0' # str | Starting index in the result set (optional) (default to '0')
    quantity = '10' # str | Quantity to be fetched (optional) (default to '10')
    sort = 'sort_example' # str | Field to use for sorting (optional)
    order = asc # str | Order of results (optional) (default to asc)
    catalogue = 'catalogue_example' # str | Catalogue ID (optional)

    try:
        # Get all Interoperability Record Bundles
        api_response = api_instance.get_all_bundles11(suspended=suspended, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order, catalogue=catalogue)
        print("The response of InteroperabilityRecordReadApi->get_all_bundles11:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordReadApi->get_all_bundles11: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **suspended** | **bool**| Suspended | [optional] [default to False]
 **keyword** | **str**| Keyword to refine the search | [optional] 
 **var_from** | **str**| Starting index in the result set | [optional] [default to &#39;0&#39;]
 **quantity** | **str**| Quantity to be fetched | [optional] [default to &#39;10&#39;]
 **sort** | **str**| Field to use for sorting | [optional] 
 **order** | **str**| Order of results | [optional] [default to asc]
 **catalogue** | **str**| Catalogue ID | [optional] 

### Return type

[**PagingInteroperabilityRecordBundle**](PagingInteroperabilityRecordBundle.md)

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

# **get_all_interoperability_record_related_resources**
> List[str] get_all_interoperability_record_related_resources(prefix, suffix)

Returns the Related Resources of a specific Interoperability Record given its id.

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_read
from interoperability_registry_python_client_read.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_read.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_read.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_read.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_read.InteroperabilityRecordReadApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'

    try:
        # Returns the Related Resources of a specific Interoperability Record given its id.
        api_response = api_instance.get_all_interoperability_record_related_resources(prefix, suffix)
        print("The response of InteroperabilityRecordReadApi->get_all_interoperability_record_related_resources:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordReadApi->get_all_interoperability_record_related_resources: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 

### Return type

**List[str]**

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

# **get_draft_interoperability_record**
> InteroperabilityRecord get_draft_interoperability_record(prefix, suffix)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_read
from interoperability_registry_python_client_read.models.interoperability_record import InteroperabilityRecord
from interoperability_registry_python_client_read.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_read.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_read.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_read.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_read.InteroperabilityRecordReadApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'

    try:
        api_response = api_instance.get_draft_interoperability_record(prefix, suffix)
        print("The response of InteroperabilityRecordReadApi->get_draft_interoperability_record:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordReadApi->get_draft_interoperability_record: %s\n" % e)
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

# **get_interoperability_record**
> InteroperabilityRecord get_interoperability_record(prefix, suffix, catalogue_id=catalogue_id)

Returns the Interoperability Record with the given id.

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_read
from interoperability_registry_python_client_read.models.interoperability_record import InteroperabilityRecord
from interoperability_registry_python_client_read.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_read.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_read.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_read.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_read.InteroperabilityRecordReadApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    catalogue_id = 'eosc' # str |  (optional) (default to 'eosc')

    try:
        # Returns the Interoperability Record with the given id.
        api_response = api_instance.get_interoperability_record(prefix, suffix, catalogue_id=catalogue_id)
        print("The response of InteroperabilityRecordReadApi->get_interoperability_record:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordReadApi->get_interoperability_record: %s\n" % e)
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

# **get_interoperability_record_bundle**
> InteroperabilityRecordBundle get_interoperability_record_bundle(prefix, suffix, catalogue_id=catalogue_id)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_read
from interoperability_registry_python_client_read.models.interoperability_record_bundle import InteroperabilityRecordBundle
from interoperability_registry_python_client_read.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_read.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_read.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_read.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_read.InteroperabilityRecordReadApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    catalogue_id = 'eosc' # str |  (optional) (default to 'eosc')

    try:
        api_response = api_instance.get_interoperability_record_bundle(prefix, suffix, catalogue_id=catalogue_id)
        print("The response of InteroperabilityRecordReadApi->get_interoperability_record_bundle:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordReadApi->get_interoperability_record_bundle: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **catalogue_id** | **str**|  | [optional] [default to &#39;eosc&#39;]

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

# **get_interoperability_records_by_provider**
> PagingInteroperabilityRecordBundle get_interoperability_records_by_provider(prefix, suffix, catalogue_id=catalogue_id, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_read
from interoperability_registry_python_client_read.models.paging_interoperability_record_bundle import PagingInteroperabilityRecordBundle
from interoperability_registry_python_client_read.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_read.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_read.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_read.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_read.InteroperabilityRecordReadApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    catalogue_id = 'eosc' # str |  (optional) (default to 'eosc')
    keyword = 'keyword_example' # str | Keyword to refine the search (optional)
    var_from = '0' # str | Starting index in the result set (optional) (default to '0')
    quantity = '10' # str | Quantity to be fetched (optional) (default to '10')
    sort = 'sort_example' # str | Field to use for sorting (optional)
    order = asc # str | Order of results (optional) (default to asc)

    try:
        api_response = api_instance.get_interoperability_records_by_provider(prefix, suffix, catalogue_id=catalogue_id, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order)
        print("The response of InteroperabilityRecordReadApi->get_interoperability_records_by_provider:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordReadApi->get_interoperability_records_by_provider: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **catalogue_id** | **str**|  | [optional] [default to &#39;eosc&#39;]
 **keyword** | **str**| Keyword to refine the search | [optional] 
 **var_from** | **str**| Starting index in the result set | [optional] [default to &#39;0&#39;]
 **quantity** | **str**| Quantity to be fetched | [optional] [default to &#39;10&#39;]
 **sort** | **str**| Field to use for sorting | [optional] 
 **order** | **str**| Order of results | [optional] [default to asc]

### Return type

[**PagingInteroperabilityRecordBundle**](PagingInteroperabilityRecordBundle.md)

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

# **get_my_draft_interoperability_records**
> List[InteroperabilityRecordBundle] get_my_draft_interoperability_records()

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_read
from interoperability_registry_python_client_read.models.interoperability_record_bundle import InteroperabilityRecordBundle
from interoperability_registry_python_client_read.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_read.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_read.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_read.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_read.InteroperabilityRecordReadApi(api_client)

    try:
        api_response = api_instance.get_my_draft_interoperability_records()
        print("The response of InteroperabilityRecordReadApi->get_my_draft_interoperability_records:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordReadApi->get_my_draft_interoperability_records: %s\n" % e)
```



### Parameters

This endpoint does not need any parameter.

### Return type

[**List[InteroperabilityRecordBundle]**](InteroperabilityRecordBundle.md)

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

# **get_my_interoperability_records**
> List[InteroperabilityRecordBundle] get_my_interoperability_records()

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_read
from interoperability_registry_python_client_read.models.interoperability_record_bundle import InteroperabilityRecordBundle
from interoperability_registry_python_client_read.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_read.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_read.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_read.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_read.InteroperabilityRecordReadApi(api_client)

    try:
        api_response = api_instance.get_my_interoperability_records()
        print("The response of InteroperabilityRecordReadApi->get_my_interoperability_records:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordReadApi->get_my_interoperability_records: %s\n" % e)
```



### Parameters

This endpoint does not need any parameter.

### Return type

[**List[InteroperabilityRecordBundle]**](InteroperabilityRecordBundle.md)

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

# **logging_info_history3**
> PagingLoggingInfo logging_info_history3(prefix, suffix, catalogue_id=catalogue_id)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_read
from interoperability_registry_python_client_read.models.paging_logging_info import PagingLoggingInfo
from interoperability_registry_python_client_read.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_read.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_read.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_read.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_read.InteroperabilityRecordReadApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    catalogue_id = 'eosc' # str |  (optional) (default to 'eosc')

    try:
        api_response = api_instance.logging_info_history3(prefix, suffix, catalogue_id=catalogue_id)
        print("The response of InteroperabilityRecordReadApi->logging_info_history3:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordReadApi->logging_info_history3: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **catalogue_id** | **str**|  | [optional] [default to &#39;eosc&#39;]

### Return type

[**PagingLoggingInfo**](PagingLoggingInfo.md)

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

