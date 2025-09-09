package org.openapitools.client.api;

import org.openapitools.client.ApiClient;

import org.openapitools.client.model.InteroperabilityRecord;
import org.openapitools.client.model.InteroperabilityRecordBundle;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Arrays;
import java.util.stream.Collectors;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.client.WebClient.ResponseSpec;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Flux;

@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-09-09T18:15:00.040876185+03:00[Europe/Athens]", comments = "Generator version: 7.14.0")
public class InteroperabilityRecordWriteApi {
    private ApiClient apiClient;

    public InteroperabilityRecordWriteApi() {
        this(new ApiClient());
    }

    public InteroperabilityRecordWriteApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    
    /**
     * Creates a new Interoperability Record.
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecord The interoperabilityRecord parameter
     * @return InteroperabilityRecord
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec add3RequestCreation(@javax.annotation.Nonnull InteroperabilityRecord interoperabilityRecord) throws WebClientResponseException {
        Object postBody = interoperabilityRecord;
        // verify the required parameter 'interoperabilityRecord' is set
        if (interoperabilityRecord == null) {
            throw new WebClientResponseException("Missing the required parameter 'interoperabilityRecord' when calling add3", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
        };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<InteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecord>() {};
        return apiClient.invokeAPI("/interoperabilityRecord", HttpMethod.POST, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * Creates a new Interoperability Record.
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecord The interoperabilityRecord parameter
     * @return InteroperabilityRecord
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<InteroperabilityRecord> add3(@javax.annotation.Nonnull InteroperabilityRecord interoperabilityRecord) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecord>() {};
        return add3RequestCreation(interoperabilityRecord).bodyToMono(localVarReturnType);
    }

    /**
     * Creates a new Interoperability Record.
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecord The interoperabilityRecord parameter
     * @return ResponseEntity&lt;InteroperabilityRecord&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<InteroperabilityRecord>> add3WithHttpInfo(@javax.annotation.Nonnull InteroperabilityRecord interoperabilityRecord) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecord>() {};
        return add3RequestCreation(interoperabilityRecord).toEntity(localVarReturnType);
    }

    /**
     * Creates a new Interoperability Record.
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecord The interoperabilityRecord parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec add3WithResponseSpec(@javax.annotation.Nonnull InteroperabilityRecord interoperabilityRecord) throws WebClientResponseException {
        return add3RequestCreation(interoperabilityRecord);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecordBundle The interoperabilityRecordBundle parameter
     * @return InteroperabilityRecordBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec add8RequestCreation(@javax.annotation.Nonnull InteroperabilityRecordBundle interoperabilityRecordBundle) throws WebClientResponseException {
        Object postBody = interoperabilityRecordBundle;
        // verify the required parameter 'interoperabilityRecordBundle' is set
        if (interoperabilityRecordBundle == null) {
            throw new WebClientResponseException("Missing the required parameter 'interoperabilityRecordBundle' when calling add8", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
        };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<InteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecordBundle>() {};
        return apiClient.invokeAPI("/interoperabilityRecord/addInteroperabilityRecordBundle", HttpMethod.POST, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecordBundle The interoperabilityRecordBundle parameter
     * @return InteroperabilityRecordBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<InteroperabilityRecordBundle> add8(@javax.annotation.Nonnull InteroperabilityRecordBundle interoperabilityRecordBundle) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecordBundle>() {};
        return add8RequestCreation(interoperabilityRecordBundle).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecordBundle The interoperabilityRecordBundle parameter
     * @return ResponseEntity&lt;InteroperabilityRecordBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<InteroperabilityRecordBundle>> add8WithHttpInfo(@javax.annotation.Nonnull InteroperabilityRecordBundle interoperabilityRecordBundle) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecordBundle>() {};
        return add8RequestCreation(interoperabilityRecordBundle).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecordBundle The interoperabilityRecordBundle parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec add8WithResponseSpec(@javax.annotation.Nonnull InteroperabilityRecordBundle interoperabilityRecordBundle) throws WebClientResponseException {
        return add8RequestCreation(interoperabilityRecordBundle);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecordBundle The interoperabilityRecordBundle parameter
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec addBulk5RequestCreation(@javax.annotation.Nonnull List<InteroperabilityRecordBundle> interoperabilityRecordBundle) throws WebClientResponseException {
        Object postBody = interoperabilityRecordBundle;
        // verify the required parameter 'interoperabilityRecordBundle' is set
        if (interoperabilityRecordBundle == null) {
            throw new WebClientResponseException("Missing the required parameter 'interoperabilityRecordBundle' when calling addBulk5", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
        };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<Void> localVarReturnType = new ParameterizedTypeReference<Void>() {};
        return apiClient.invokeAPI("/interoperabilityRecord/addBulk", HttpMethod.POST, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecordBundle The interoperabilityRecordBundle parameter
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<Void> addBulk5(@javax.annotation.Nonnull List<InteroperabilityRecordBundle> interoperabilityRecordBundle) throws WebClientResponseException {
        ParameterizedTypeReference<Void> localVarReturnType = new ParameterizedTypeReference<Void>() {};
        return addBulk5RequestCreation(interoperabilityRecordBundle).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecordBundle The interoperabilityRecordBundle parameter
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<Void>> addBulk5WithHttpInfo(@javax.annotation.Nonnull List<InteroperabilityRecordBundle> interoperabilityRecordBundle) throws WebClientResponseException {
        ParameterizedTypeReference<Void> localVarReturnType = new ParameterizedTypeReference<Void>() {};
        return addBulk5RequestCreation(interoperabilityRecordBundle).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecordBundle The interoperabilityRecordBundle parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec addBulk5WithResponseSpec(@javax.annotation.Nonnull List<InteroperabilityRecordBundle> interoperabilityRecordBundle) throws WebClientResponseException {
        return addBulk5RequestCreation(interoperabilityRecordBundle);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecord The interoperabilityRecord parameter
     * @return InteroperabilityRecord
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec addDraftInteroperabilityRecordRequestCreation(@javax.annotation.Nonnull InteroperabilityRecord interoperabilityRecord) throws WebClientResponseException {
        Object postBody = interoperabilityRecord;
        // verify the required parameter 'interoperabilityRecord' is set
        if (interoperabilityRecord == null) {
            throw new WebClientResponseException("Missing the required parameter 'interoperabilityRecord' when calling addDraftInteroperabilityRecord", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
        };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<InteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecord>() {};
        return apiClient.invokeAPI("/interoperabilityRecord/draft", HttpMethod.POST, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecord The interoperabilityRecord parameter
     * @return InteroperabilityRecord
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<InteroperabilityRecord> addDraftInteroperabilityRecord(@javax.annotation.Nonnull InteroperabilityRecord interoperabilityRecord) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecord>() {};
        return addDraftInteroperabilityRecordRequestCreation(interoperabilityRecord).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecord The interoperabilityRecord parameter
     * @return ResponseEntity&lt;InteroperabilityRecord&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<InteroperabilityRecord>> addDraftInteroperabilityRecordWithHttpInfo(@javax.annotation.Nonnull InteroperabilityRecord interoperabilityRecord) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecord>() {};
        return addDraftInteroperabilityRecordRequestCreation(interoperabilityRecord).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecord The interoperabilityRecord parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec addDraftInteroperabilityRecordWithResponseSpec(@javax.annotation.Nonnull InteroperabilityRecord interoperabilityRecord) throws WebClientResponseException {
        return addDraftInteroperabilityRecordRequestCreation(interoperabilityRecord);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @param actionType The actionType parameter
     * @param comment The comment parameter
     * @return InteroperabilityRecordBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec auditResource1RequestCreation(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nonnull String catalogueId, @javax.annotation.Nonnull String actionType, @javax.annotation.Nullable String comment) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'prefix' is set
        if (prefix == null) {
            throw new WebClientResponseException("Missing the required parameter 'prefix' when calling auditResource1", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'suffix' is set
        if (suffix == null) {
            throw new WebClientResponseException("Missing the required parameter 'suffix' when calling auditResource1", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'catalogueId' is set
        if (catalogueId == null) {
            throw new WebClientResponseException("Missing the required parameter 'catalogueId' when calling auditResource1", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'actionType' is set
        if (actionType == null) {
            throw new WebClientResponseException("Missing the required parameter 'actionType' when calling auditResource1", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        pathParams.put("prefix", prefix);
        pathParams.put("suffix", suffix);

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "catalogueId", catalogueId));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "comment", comment));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "actionType", actionType));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<InteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecordBundle>() {};
        return apiClient.invokeAPI("/interoperabilityRecord/auditResource/{prefix}/{suffix}", HttpMethod.PATCH, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @param actionType The actionType parameter
     * @param comment The comment parameter
     * @return InteroperabilityRecordBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<InteroperabilityRecordBundle> auditResource1(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nonnull String catalogueId, @javax.annotation.Nonnull String actionType, @javax.annotation.Nullable String comment) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecordBundle>() {};
        return auditResource1RequestCreation(prefix, suffix, catalogueId, actionType, comment).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @param actionType The actionType parameter
     * @param comment The comment parameter
     * @return ResponseEntity&lt;InteroperabilityRecordBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<InteroperabilityRecordBundle>> auditResource1WithHttpInfo(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nonnull String catalogueId, @javax.annotation.Nonnull String actionType, @javax.annotation.Nullable String comment) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecordBundle>() {};
        return auditResource1RequestCreation(prefix, suffix, catalogueId, actionType, comment).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @param actionType The actionType parameter
     * @param comment The comment parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec auditResource1WithResponseSpec(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nonnull String catalogueId, @javax.annotation.Nonnull String actionType, @javax.annotation.Nullable String comment) throws WebClientResponseException {
        return auditResource1RequestCreation(prefix, suffix, catalogueId, actionType, comment);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return InteroperabilityRecord
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec delete4RequestCreation(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'prefix' is set
        if (prefix == null) {
            throw new WebClientResponseException("Missing the required parameter 'prefix' when calling delete4", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'suffix' is set
        if (suffix == null) {
            throw new WebClientResponseException("Missing the required parameter 'suffix' when calling delete4", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        pathParams.put("prefix", prefix);
        pathParams.put("suffix", suffix);

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "catalogue_id", catalogueId));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<InteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecord>() {};
        return apiClient.invokeAPI("/interoperabilityRecord/{prefix}/{suffix}", HttpMethod.DELETE, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return InteroperabilityRecord
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<InteroperabilityRecord> delete4(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecord>() {};
        return delete4RequestCreation(prefix, suffix, catalogueId).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return ResponseEntity&lt;InteroperabilityRecord&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<InteroperabilityRecord>> delete4WithHttpInfo(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecord>() {};
        return delete4RequestCreation(prefix, suffix, catalogueId).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec delete4WithResponseSpec(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        return delete4RequestCreation(prefix, suffix, catalogueId);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @return InteroperabilityRecord
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec deleteDraftInteroperabilityRecordRequestCreation(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'prefix' is set
        if (prefix == null) {
            throw new WebClientResponseException("Missing the required parameter 'prefix' when calling deleteDraftInteroperabilityRecord", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'suffix' is set
        if (suffix == null) {
            throw new WebClientResponseException("Missing the required parameter 'suffix' when calling deleteDraftInteroperabilityRecord", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        pathParams.put("prefix", prefix);
        pathParams.put("suffix", suffix);

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<InteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecord>() {};
        return apiClient.invokeAPI("/interoperabilityRecord/draft/{prefix}/{suffix}", HttpMethod.DELETE, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @return InteroperabilityRecord
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<InteroperabilityRecord> deleteDraftInteroperabilityRecord(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecord>() {};
        return deleteDraftInteroperabilityRecordRequestCreation(prefix, suffix).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @return ResponseEntity&lt;InteroperabilityRecord&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<InteroperabilityRecord>> deleteDraftInteroperabilityRecordWithHttpInfo(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecord>() {};
        return deleteDraftInteroperabilityRecordRequestCreation(prefix, suffix).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec deleteDraftInteroperabilityRecordWithResponseSpec(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix) throws WebClientResponseException {
        return deleteDraftInteroperabilityRecordRequestCreation(prefix, suffix);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param active The active parameter
     * @return InteroperabilityRecordBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec setActive3RequestCreation(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nonnull Boolean active) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'prefix' is set
        if (prefix == null) {
            throw new WebClientResponseException("Missing the required parameter 'prefix' when calling setActive3", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'suffix' is set
        if (suffix == null) {
            throw new WebClientResponseException("Missing the required parameter 'suffix' when calling setActive3", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'active' is set
        if (active == null) {
            throw new WebClientResponseException("Missing the required parameter 'active' when calling setActive3", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        pathParams.put("prefix", prefix);
        pathParams.put("suffix", suffix);

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "active", active));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<InteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecordBundle>() {};
        return apiClient.invokeAPI("/interoperabilityRecord/publish/{prefix}/{suffix}", HttpMethod.PATCH, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param active The active parameter
     * @return InteroperabilityRecordBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<InteroperabilityRecordBundle> setActive3(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nonnull Boolean active) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecordBundle>() {};
        return setActive3RequestCreation(prefix, suffix, active).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param active The active parameter
     * @return ResponseEntity&lt;InteroperabilityRecordBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<InteroperabilityRecordBundle>> setActive3WithHttpInfo(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nonnull Boolean active) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecordBundle>() {};
        return setActive3RequestCreation(prefix, suffix, active).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param active The active parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec setActive3WithResponseSpec(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nonnull Boolean active) throws WebClientResponseException {
        return setActive3RequestCreation(prefix, suffix, active);
    }

    /**
     * Suspends a specific Interoperability Record.
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecordId The interoperabilityRecordId parameter
     * @param catalogueId The catalogueId parameter
     * @param suspend The suspend parameter
     * @return InteroperabilityRecordBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec suspendInteroperabilityRecordRequestCreation(@javax.annotation.Nonnull String interoperabilityRecordId, @javax.annotation.Nonnull String catalogueId, @javax.annotation.Nonnull Boolean suspend) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'interoperabilityRecordId' is set
        if (interoperabilityRecordId == null) {
            throw new WebClientResponseException("Missing the required parameter 'interoperabilityRecordId' when calling suspendInteroperabilityRecord", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'catalogueId' is set
        if (catalogueId == null) {
            throw new WebClientResponseException("Missing the required parameter 'catalogueId' when calling suspendInteroperabilityRecord", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'suspend' is set
        if (suspend == null) {
            throw new WebClientResponseException("Missing the required parameter 'suspend' when calling suspendInteroperabilityRecord", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "interoperabilityRecordId", interoperabilityRecordId));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "catalogueId", catalogueId));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "suspend", suspend));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<InteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecordBundle>() {};
        return apiClient.invokeAPI("/interoperabilityRecord/suspend", HttpMethod.PUT, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * Suspends a specific Interoperability Record.
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecordId The interoperabilityRecordId parameter
     * @param catalogueId The catalogueId parameter
     * @param suspend The suspend parameter
     * @return InteroperabilityRecordBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<InteroperabilityRecordBundle> suspendInteroperabilityRecord(@javax.annotation.Nonnull String interoperabilityRecordId, @javax.annotation.Nonnull String catalogueId, @javax.annotation.Nonnull Boolean suspend) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecordBundle>() {};
        return suspendInteroperabilityRecordRequestCreation(interoperabilityRecordId, catalogueId, suspend).bodyToMono(localVarReturnType);
    }

    /**
     * Suspends a specific Interoperability Record.
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecordId The interoperabilityRecordId parameter
     * @param catalogueId The catalogueId parameter
     * @param suspend The suspend parameter
     * @return ResponseEntity&lt;InteroperabilityRecordBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<InteroperabilityRecordBundle>> suspendInteroperabilityRecordWithHttpInfo(@javax.annotation.Nonnull String interoperabilityRecordId, @javax.annotation.Nonnull String catalogueId, @javax.annotation.Nonnull Boolean suspend) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecordBundle>() {};
        return suspendInteroperabilityRecordRequestCreation(interoperabilityRecordId, catalogueId, suspend).toEntity(localVarReturnType);
    }

    /**
     * Suspends a specific Interoperability Record.
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecordId The interoperabilityRecordId parameter
     * @param catalogueId The catalogueId parameter
     * @param suspend The suspend parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec suspendInteroperabilityRecordWithResponseSpec(@javax.annotation.Nonnull String interoperabilityRecordId, @javax.annotation.Nonnull String catalogueId, @javax.annotation.Nonnull Boolean suspend) throws WebClientResponseException {
        return suspendInteroperabilityRecordRequestCreation(interoperabilityRecordId, catalogueId, suspend);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecord The interoperabilityRecord parameter
     * @return InteroperabilityRecord
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec transformToInteroperabilityRecordRequestCreation(@javax.annotation.Nonnull InteroperabilityRecord interoperabilityRecord) throws WebClientResponseException {
        Object postBody = interoperabilityRecord;
        // verify the required parameter 'interoperabilityRecord' is set
        if (interoperabilityRecord == null) {
            throw new WebClientResponseException("Missing the required parameter 'interoperabilityRecord' when calling transformToInteroperabilityRecord", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
        };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<InteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecord>() {};
        return apiClient.invokeAPI("/interoperabilityRecord/draft/transform", HttpMethod.PUT, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecord The interoperabilityRecord parameter
     * @return InteroperabilityRecord
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<InteroperabilityRecord> transformToInteroperabilityRecord(@javax.annotation.Nonnull InteroperabilityRecord interoperabilityRecord) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecord>() {};
        return transformToInteroperabilityRecordRequestCreation(interoperabilityRecord).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecord The interoperabilityRecord parameter
     * @return ResponseEntity&lt;InteroperabilityRecord&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<InteroperabilityRecord>> transformToInteroperabilityRecordWithHttpInfo(@javax.annotation.Nonnull InteroperabilityRecord interoperabilityRecord) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecord>() {};
        return transformToInteroperabilityRecordRequestCreation(interoperabilityRecord).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecord The interoperabilityRecord parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec transformToInteroperabilityRecordWithResponseSpec(@javax.annotation.Nonnull InteroperabilityRecord interoperabilityRecord) throws WebClientResponseException {
        return transformToInteroperabilityRecordRequestCreation(interoperabilityRecord);
    }

    /**
     * Updates the InteroperabilityRecord with the given id.
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecord The interoperabilityRecord parameter
     * @return InteroperabilityRecord
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec update4RequestCreation(@javax.annotation.Nonnull InteroperabilityRecord interoperabilityRecord) throws WebClientResponseException {
        Object postBody = interoperabilityRecord;
        // verify the required parameter 'interoperabilityRecord' is set
        if (interoperabilityRecord == null) {
            throw new WebClientResponseException("Missing the required parameter 'interoperabilityRecord' when calling update4", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
        };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<InteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecord>() {};
        return apiClient.invokeAPI("/interoperabilityRecord", HttpMethod.PUT, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * Updates the InteroperabilityRecord with the given id.
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecord The interoperabilityRecord parameter
     * @return InteroperabilityRecord
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<InteroperabilityRecord> update4(@javax.annotation.Nonnull InteroperabilityRecord interoperabilityRecord) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecord>() {};
        return update4RequestCreation(interoperabilityRecord).bodyToMono(localVarReturnType);
    }

    /**
     * Updates the InteroperabilityRecord with the given id.
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecord The interoperabilityRecord parameter
     * @return ResponseEntity&lt;InteroperabilityRecord&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<InteroperabilityRecord>> update4WithHttpInfo(@javax.annotation.Nonnull InteroperabilityRecord interoperabilityRecord) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecord>() {};
        return update4RequestCreation(interoperabilityRecord).toEntity(localVarReturnType);
    }

    /**
     * Updates the InteroperabilityRecord with the given id.
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecord The interoperabilityRecord parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec update4WithResponseSpec(@javax.annotation.Nonnull InteroperabilityRecord interoperabilityRecord) throws WebClientResponseException {
        return update4RequestCreation(interoperabilityRecord);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecordBundle The interoperabilityRecordBundle parameter
     * @return InteroperabilityRecordBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec update5RequestCreation(@javax.annotation.Nonnull InteroperabilityRecordBundle interoperabilityRecordBundle) throws WebClientResponseException {
        Object postBody = interoperabilityRecordBundle;
        // verify the required parameter 'interoperabilityRecordBundle' is set
        if (interoperabilityRecordBundle == null) {
            throw new WebClientResponseException("Missing the required parameter 'interoperabilityRecordBundle' when calling update5", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
        };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<InteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecordBundle>() {};
        return apiClient.invokeAPI("/interoperabilityRecord/updateInteroperabilityRecordBundle", HttpMethod.PUT, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecordBundle The interoperabilityRecordBundle parameter
     * @return InteroperabilityRecordBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<InteroperabilityRecordBundle> update5(@javax.annotation.Nonnull InteroperabilityRecordBundle interoperabilityRecordBundle) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecordBundle>() {};
        return update5RequestCreation(interoperabilityRecordBundle).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecordBundle The interoperabilityRecordBundle parameter
     * @return ResponseEntity&lt;InteroperabilityRecordBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<InteroperabilityRecordBundle>> update5WithHttpInfo(@javax.annotation.Nonnull InteroperabilityRecordBundle interoperabilityRecordBundle) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecordBundle>() {};
        return update5RequestCreation(interoperabilityRecordBundle).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecordBundle The interoperabilityRecordBundle parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec update5WithResponseSpec(@javax.annotation.Nonnull InteroperabilityRecordBundle interoperabilityRecordBundle) throws WebClientResponseException {
        return update5RequestCreation(interoperabilityRecordBundle);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecord The interoperabilityRecord parameter
     * @return InteroperabilityRecord
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec updateDraftInteroperabilityRecordRequestCreation(@javax.annotation.Nonnull InteroperabilityRecord interoperabilityRecord) throws WebClientResponseException {
        Object postBody = interoperabilityRecord;
        // verify the required parameter 'interoperabilityRecord' is set
        if (interoperabilityRecord == null) {
            throw new WebClientResponseException("Missing the required parameter 'interoperabilityRecord' when calling updateDraftInteroperabilityRecord", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
        };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<InteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecord>() {};
        return apiClient.invokeAPI("/interoperabilityRecord/draft", HttpMethod.PUT, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecord The interoperabilityRecord parameter
     * @return InteroperabilityRecord
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<InteroperabilityRecord> updateDraftInteroperabilityRecord(@javax.annotation.Nonnull InteroperabilityRecord interoperabilityRecord) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecord>() {};
        return updateDraftInteroperabilityRecordRequestCreation(interoperabilityRecord).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecord The interoperabilityRecord parameter
     * @return ResponseEntity&lt;InteroperabilityRecord&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<InteroperabilityRecord>> updateDraftInteroperabilityRecordWithHttpInfo(@javax.annotation.Nonnull InteroperabilityRecord interoperabilityRecord) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecord>() {};
        return updateDraftInteroperabilityRecordRequestCreation(interoperabilityRecord).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecord The interoperabilityRecord parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec updateDraftInteroperabilityRecordWithResponseSpec(@javax.annotation.Nonnull InteroperabilityRecord interoperabilityRecord) throws WebClientResponseException {
        return updateDraftInteroperabilityRecordRequestCreation(interoperabilityRecord);
    }

    /**
     * Validates the Interoperability Record without actually changing the repository.
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecord The interoperabilityRecord parameter
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec validate4RequestCreation(@javax.annotation.Nonnull InteroperabilityRecord interoperabilityRecord) throws WebClientResponseException {
        Object postBody = interoperabilityRecord;
        // verify the required parameter 'interoperabilityRecord' is set
        if (interoperabilityRecord == null) {
            throw new WebClientResponseException("Missing the required parameter 'interoperabilityRecord' when calling validate4", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
        };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<Void> localVarReturnType = new ParameterizedTypeReference<Void>() {};
        return apiClient.invokeAPI("/interoperabilityRecord/validate", HttpMethod.POST, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * Validates the Interoperability Record without actually changing the repository.
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecord The interoperabilityRecord parameter
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<Void> validate4(@javax.annotation.Nonnull InteroperabilityRecord interoperabilityRecord) throws WebClientResponseException {
        ParameterizedTypeReference<Void> localVarReturnType = new ParameterizedTypeReference<Void>() {};
        return validate4RequestCreation(interoperabilityRecord).bodyToMono(localVarReturnType);
    }

    /**
     * Validates the Interoperability Record without actually changing the repository.
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecord The interoperabilityRecord parameter
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<Void>> validate4WithHttpInfo(@javax.annotation.Nonnull InteroperabilityRecord interoperabilityRecord) throws WebClientResponseException {
        ParameterizedTypeReference<Void> localVarReturnType = new ParameterizedTypeReference<Void>() {};
        return validate4RequestCreation(interoperabilityRecord).toEntity(localVarReturnType);
    }

    /**
     * Validates the Interoperability Record without actually changing the repository.
     * 
     * <p><b>200</b> - OK
     * @param interoperabilityRecord The interoperabilityRecord parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec validate4WithResponseSpec(@javax.annotation.Nonnull InteroperabilityRecord interoperabilityRecord) throws WebClientResponseException {
        return validate4RequestCreation(interoperabilityRecord);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param active The active parameter
     * @param status The status parameter
     * @return InteroperabilityRecordBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec verifyRequestCreation(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable Boolean active, @javax.annotation.Nullable String status) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'prefix' is set
        if (prefix == null) {
            throw new WebClientResponseException("Missing the required parameter 'prefix' when calling verify", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'suffix' is set
        if (suffix == null) {
            throw new WebClientResponseException("Missing the required parameter 'suffix' when calling verify", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        pathParams.put("prefix", prefix);
        pathParams.put("suffix", suffix);

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "active", active));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "status", status));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<InteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecordBundle>() {};
        return apiClient.invokeAPI("/interoperabilityRecord/verify/{prefix}/{suffix}", HttpMethod.PATCH, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param active The active parameter
     * @param status The status parameter
     * @return InteroperabilityRecordBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<InteroperabilityRecordBundle> verify(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable Boolean active, @javax.annotation.Nullable String status) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecordBundle>() {};
        return verifyRequestCreation(prefix, suffix, active, status).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param active The active parameter
     * @param status The status parameter
     * @return ResponseEntity&lt;InteroperabilityRecordBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<InteroperabilityRecordBundle>> verifyWithHttpInfo(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable Boolean active, @javax.annotation.Nullable String status) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecordBundle>() {};
        return verifyRequestCreation(prefix, suffix, active, status).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param active The active parameter
     * @param status The status parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec verifyWithResponseSpec(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable Boolean active, @javax.annotation.Nullable String status) throws WebClientResponseException {
        return verifyRequestCreation(prefix, suffix, active, status);
    }
}
