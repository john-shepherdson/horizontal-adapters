# InteroperabilityRecord


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **str** |  | 
**catalogue_id** | **str** |  | 
**provider_id** | **str** |  | 
**node** | **str** |  | [optional] 
**identifier_info** | [**IdentifierInfo**](IdentifierInfo.md) |  | 
**creators** | [**List[Creator]**](Creator.md) |  | 
**title** | **str** |  | 
**publication_year** | **int** |  | 
**resource_types_info** | [**List[ResourceTypeInfo]**](ResourceTypeInfo.md) |  | 
**created** | **str** |  | [optional] 
**updated** | **str** |  | [optional] 
**related_standards** | [**List[RelatedStandard]**](RelatedStandard.md) |  | [optional] 
**rights** | [**List[Right]**](Right.md) |  | 
**description** | **str** |  | 
**status** | **str** |  | 
**domain** | **str** |  | [optional] 
**eosc_guideline_type** | **str** |  | 
**eosc_integration_options** | **List[str]** |  | [optional] 
**alternative_identifiers** | [**List[AlternativeIdentifier]**](AlternativeIdentifier.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.interoperability_record import InteroperabilityRecord

# TODO update the JSON string below
json = "{}"
# create an instance of InteroperabilityRecord from a JSON string
interoperability_record_instance = InteroperabilityRecord.from_json(json)
# print the JSON string representation of the object
print(InteroperabilityRecord.to_json())

# convert the object into a dict
interoperability_record_dict = interoperability_record_instance.to_dict()
# create an instance of InteroperabilityRecord from a dict
interoperability_record_from_dict = InteroperabilityRecord.from_dict(interoperability_record_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


